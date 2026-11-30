const API='http://localhost:8080/api';
const esc=v=>String(v??'').replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
const sb=s=>`<span class="status-badge status-${String(s).toLowerCase()}">${esc(s)}</span>`;
const pb=p=>`<span class="priority-badge priority-${String(p).toLowerCase()}">${esc(p)}</span>`;
async function request(path,options={}){const r=await fetch(API+path,{headers:{'Content-Type':'application/json'},...options});const body=await r.json().catch(()=>({}));if(!r.ok)throw Error(body.error||body.message||'Request failed');return body;}
async function loadEmergencies(){
  try{
    const [items,ambulances]=await Promise.all([request('/emergencies'),request('/ambulances')]);
    const byId=new Map(ambulances.map(a=>[a.id,a.code]));
    document.getElementById('emergencyRows').innerHTML=items.map(e=>{
      const action=e.status==='PENDING'?`<button class="table-action" onclick="dispatchEmergency(${e.id})">Dispatch</button>`:e.status==='DISPATCHED'?`<button class="table-action complete" onclick="completeEmergency(${e.id})">Complete</button>`:'<span class="muted">—</span>';
      return `<tr><td>#${e.id}</td><td><strong>${esc(e.patientName)}</strong><br><span class="muted">${esc(e.description)}</span></td><td>${pb(e.priority)}</td><td>${sb(e.status)}</td><td>${e.ambulanceId?esc(byId.get(e.ambulanceId)||('AMB-'+e.ambulanceId)):'—'}</td><td>${action}</td></tr>`;
    }).join('')||'<tr><td colspan="6">No emergencies registered yet.</td></tr>';
  }catch(e){document.getElementById('emergencyRows').innerHTML=`<tr><td colspan="6">${esc(e.message)}. Is the backend running?</td></tr>`;}
}
async function dispatchEmergency(id){try{await request(`/emergencies/${id}/dispatch`,{method:'POST'});showMessage('Emergency dispatched successfully.');await loadEmergencies();}catch(e){showMessage(e.message,true);}}
async function completeEmergency(id){try{await request(`/emergencies/${id}/complete`,{method:'POST'});showMessage('Emergency completed and ambulance released.');await loadEmergencies();}catch(e){showMessage(e.message,true);}}
function showMessage(message,error=false){const el=document.getElementById('formMessage');el.textContent=message;el.classList.toggle('error',error);}
document.getElementById('emergencyForm').addEventListener('submit',async e=>{
  e.preventDefault();const f=new FormData(e.currentTarget);
  const payload={patientName:f.get('patientName').trim(),phone:f.get('phone').trim(),description:f.get('description').trim(),priority:f.get('priority'),latitude:Number(f.get('latitude')),longitude:Number(f.get('longitude'))};
  try{await request('/emergencies',{method:'POST',body:JSON.stringify(payload)});e.currentTarget.reset();e.currentTarget.elements.latitude.value='21.220';e.currentTarget.elements.longitude.value='81.330';showMessage('Emergency registered. You can now dispatch it from the queue.');await loadEmergencies();}catch(err){showMessage(err.message,true);}
});
document.getElementById('refreshEmergencies').addEventListener('click',loadEmergencies);
document.addEventListener('DOMContentLoaded',loadEmergencies);
