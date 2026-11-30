const API = 'http://localhost:8080/api';
async function getJson(path) {
  const response = await fetch(API + path);
  if (!response.ok) throw new Error('API request failed: ' + response.status);
  return response.json();
}
function statusBadge(status) {
  const key = String(status || '').toLowerCase();
  return `<span class="status-badge status-${key}">${escapeHtml(status || 'UNKNOWN')}</span>`;
}
function priorityBadge(priority) {
  const key = String(priority || '').toLowerCase();
  return `<span class="priority-badge priority-${key}">${escapeHtml(priority || 'UNKNOWN')}</span>`;
}
function escapeHtml(value) {
  return String(value ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
}
async function loadDashboard() {
  try {
    const [stats, ambulances, emergencies, hospitals] = await Promise.all([
      getJson('/dashboard'), getJson('/ambulances'), getJson('/emergencies'), getJson('/hospitals')
    ]);
    ['totalAmbulances','availableAmbulances','activeEmergencies','pendingEmergencies'].forEach(k => {
      const el = document.getElementById(k); if (el) el.textContent = stats[k] ?? 0;
    });
    const fleetRows = document.getElementById('fleetRows');
    if (fleetRows) fleetRows.innerHTML = ambulances.map(a => `<tr><td class="unit-code">${escapeHtml(a.code)}</td><td>${escapeHtml(a.driverName)}</td><td>${Number(a.latitude).toFixed(3)}, ${Number(a.longitude).toFixed(3)}</td><td>${statusBadge(a.status)}</td></tr>`).join('');
    const recent = document.getElementById('recentEmergencies');
    if (recent) recent.innerHTML = emergencies.slice(0, 5).map(e => `<div class="activity-item"><div class="activity-symbol">✚</div><div><strong>${escapeHtml(e.patientName)} <span class="status">${statusBadge(e.status)}</span></strong><small>${escapeHtml(e.description)} · ${priorityBadge(e.priority)}</small></div></div>`).join('') || '<div class="empty-state">No emergency calls yet. Register a demo call to get started.</div>';
    const mapEl = document.getElementById('dashboardMap');
    if (mapEl && window.L) {
      const map = L.map(mapEl).setView([21.218, 81.325], 12);
      L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {maxZoom:19, attribution:'&copy; OpenStreetMap'}).addTo(map);
      ambulances.forEach(a => L.circleMarker([a.latitude,a.longitude], {radius:8,color:a.status==='AVAILABLE'?'#31c48d':'#f5a742',fillOpacity:.9}).addTo(map).bindPopup(`<b>${escapeHtml(a.code)}</b><br>${escapeHtml(a.driverName)}<br>${escapeHtml(a.status)}`));
      hospitals.forEach(h => L.circleMarker([h.latitude,h.longitude], {radius:7,color:'#f46b76',fillColor:'#f46b76',fillOpacity:.8}).addTo(map).bindPopup(`<b>${escapeHtml(h.name)}</b><br>Available beds: ${h.availableBeds}`));
    } else if (mapEl) mapEl.innerHTML = '<div class="empty-state">Map library could not load. Check your internet connection.</div>';
  } catch (e) {
    const recent = document.getElementById('recentEmergencies');
    if (recent) recent.innerHTML = '<div class="empty-state">Cannot connect to backend. Start Spring Boot on port 8080, then refresh.</div>';
    console.error(e);
  }
}
document.addEventListener('DOMContentLoaded', loadDashboard);
