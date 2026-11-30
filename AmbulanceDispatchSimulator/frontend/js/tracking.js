const API = 'http://localhost:8080/api';
const esc = value => String(value ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
const badge = s => `<span class="status-badge status-${String(s).toLowerCase()}">${esc(s)}</span>`;
let trackingMap, ambulanceMarkers = new Map(), demoUnits = [];
async function refreshTracking() {
  try {
    const [units, hospitals] = await Promise.all([
      fetch(API + '/ambulances').then(r => {if(!r.ok) throw Error(); return r.json();}),
      fetch(API + '/hospitals').then(r => {if(!r.ok) throw Error(); return r.json();})
    ]);
    demoUnits = units;
    if (!trackingMap) {
      trackingMap = L.map('trackingMap').setView([21.218,81.325],12);
      L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png',{maxZoom:19,attribution:'&copy; OpenStreetMap'}).addTo(trackingMap);
      hospitals.forEach(h => L.circleMarker([h.latitude,h.longitude],{radius:8,color:'#f46b76',fillColor:'#f46b76',fillOpacity:.9}).addTo(trackingMap).bindPopup(`<b>${esc(h.name)}</b><br>${esc(h.address)}<br>Beds: ${h.availableBeds}`));
    }
    units.forEach(a => {
      let marker = ambulanceMarkers.get(a.id);
      if (!marker) {
        marker = L.circleMarker([a.latitude,a.longitude],{radius:9,color:a.status==='AVAILABLE'?'#31c48d':'#f5a742',fillOpacity:.95}).addTo(trackingMap);
        ambulanceMarkers.set(a.id,marker);
      } else {
        marker.setStyle({color:a.status==='AVAILABLE'?'#31c48d':'#f5a742'});
      }
      marker.bindPopup(`<b>${esc(a.code)}</b><br>${esc(a.driverName)}<br>${esc(a.status)}`);
    });
    document.getElementById('trackingRows').innerHTML = units.map(a=>`<tr><td class="unit-code">${esc(a.code)}</td><td>${esc(a.driverName)}</td><td>${Number(a.latitude).toFixed(5)}</td><td>${Number(a.longitude).toFixed(5)}</td><td>${badge(a.status)}</td></tr>`).join('');
  } catch(e) {
    document.getElementById('trackingRows').innerHTML='<tr><td colspan="5">Backend unavailable. Start Spring Boot, then refresh.</td></tr>';
  }
}
function simulateMovement() {
  if (!trackingMap || !demoUnits.length) return;
  demoUnits.filter(a=>a.status==='BUSY').forEach(a=>{
    const marker=ambulanceMarkers.get(a.id);
    if (!marker) return;
    const p=marker.getLatLng();
    const next=L.latLng(p.lat+(Math.random()-.45)*.0009,p.lng+(Math.random()-.45)*.0009);
    marker.setLatLng(next);
  });
}
document.addEventListener('DOMContentLoaded',()=>{refreshTracking().then(()=>setInterval(simulateMovement,2200));});
