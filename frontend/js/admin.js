const API = window.APRAVA_CONFIG.API_BASE_URL;
function token(){return sessionStorage.getItem("aprava_admin_token");}
async function adminApi(path, options={}) {
 const res=await fetch(API+path,{...options,headers:{"Content-Type":"application/json","Authorization":"Bearer "+token(),...(options.headers||{})}});
 const data=res.status===204?null:await res.json().catch(()=>({}));
 if(res.status===401||res.status===403){sessionStorage.removeItem("aprava_admin_token");location.href="login.html";throw new Error("Session expired. Please log in again.");}
 if(!res.ok)throw new Error(data.error||"Request failed");return data;
}
document.addEventListener("DOMContentLoaded",()=>{
 const login=document.querySelector("#admin-login");
 if(login) login.addEventListener("submit",async e=>{e.preventDefault();const msg=document.querySelector("#login-message");try{const d=await apiRequest("/auth/login",{method:"POST",body:JSON.stringify({email:login.email.value,password:login.password.value})});sessionStorage.setItem("aprava_admin_token",d.token);location.href="dashboard.html";}catch(err){msg.textContent=err.message;}});
 if(document.body.dataset.adminPage && !token()) location.href="login.html";
 const logout=document.querySelector("#logout");if(logout)logout.addEventListener("click",()=>{sessionStorage.removeItem("aprava_admin_token");location.href="login.html";});
 if(document.body.dataset.adminPage==="dashboard") loadDashboard();
 if(document.body.dataset.adminPage==="enquiries") loadTable("/enquiries","enquiries-table",["id","name","email","service","status","createdAt"]);
 if(document.body.dataset.adminPage==="quotes") loadTable("/quotes","quotes-table",["id","name","email","product","quantity","status","createdAt"]);
 if(document.body.dataset.adminPage==="products") loadProductsAdmin();
 if(document.body.dataset.adminPage==="services") loadServicesAdmin();
});
async function loadDashboard(){try{const d=await adminApi("/dashboard");Object.entries(d).forEach(([k,v])=>{const el=document.querySelector(`[data-stat="${k}"]`);if(el)el.textContent=v;});}catch(e){alert(e.message);}}
async function loadTable(path,id,cols){const el=document.getElementById(id);try{const rows=await adminApi(path);el.innerHTML=rows.map(r=>`<tr>${cols.map(c=>`<td>${escapeHtml(r[c]??"")}</td>`).join("")}<td><select data-status="${r.id}"><option>NEW</option><option>IN_PROGRESS</option><option>CONTACTED</option><option>COMPLETED</option><option>CLOSED</option></select><button data-update="${r.id}">Update</button></td></tr>`).join("");el.querySelectorAll("[data-update]").forEach(b=>b.onclick=async()=>{const id=b.dataset.update;const status=el.querySelector(`[data-status="${id}"]`).value;await adminApi(`${path}/${id}`,{method:"PATCH",body:JSON.stringify({status})});alert("Status updated");});}catch(e){el.innerHTML=`<tr><td>${escapeHtml(e.message)}</td></tr>`;}}
async function loadProductsAdmin(){const el=document.getElementById("products-table");try{const rows=await adminApi("/products");el.innerHTML=rows.map(p=>`<tr><td>${p.id}</td><td>${escapeHtml(p.name)}</td><td>${escapeHtml(p.category)}</td><td>${p.active}</td><td><button data-delete="${p.id}">Delete</button></td></tr>`).join("");el.querySelectorAll("[data-delete]").forEach(b=>b.onclick=async()=>{if(confirm("Delete this product?")){await adminApi("/products/"+b.dataset.delete,{method:"DELETE"});loadProductsAdmin();}});}catch(e){el.textContent=e.message;}}

async function loadServicesAdmin(){const el=document.getElementById("services-table");try{const rows=await adminApi("/services");el.innerHTML=rows.map(s=>`<tr><td>${s.id}</td><td>${escapeHtml(s.name)}</td><td>${escapeHtml(s.category)}</td><td>${s.active}</td></tr>`).join("");}catch(e){el.innerHTML=`<tr><td>${escapeHtml(e.message)}</td></tr>`;}}
