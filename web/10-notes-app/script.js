let notes=JSON.parse(localStorage.getItem('notes')||'[]');
const COLORS=['#fef08a','#bbf7d0','#bfdbfe','#fbcfe8','#fed7aa'];
function save(){localStorage.setItem('notes',JSON.stringify(notes));render()}
function render(){const q=document.getElementById('search').value.toLowerCase(),grid=document.getElementById('grid');
 grid.innerHTML='';notes.filter(n=>(n.title+n.body).toLowerCase().includes(q)).forEach(n=>{
  const div=document.createElement('div');div.style.cssText=`background:${n.color};color:#1e293b;border-radius:12px;padding:14px`;
  div.innerHTML=`<strong></strong><p style="white-space:pre-wrap"></p><small>${n.date}</small> <button class="ghost" style="color:#1e293b">Delete</button>`;
  div.querySelector('strong').textContent=n.title||'Untitled';
  div.querySelector('p').textContent=n.body;
  div.querySelector('button').onclick=()=>{notes=notes.filter(x=>x!==n);save()};grid.appendChild(div)});
 if(!grid.children.length)grid.innerHTML='<p>No notes yet.</p>'}
document.getElementById('add').onclick=()=>{const body=document.getElementById('body').value.trim();
 if(!body&&!document.getElementById('title').value.trim())return;
 notes.unshift({title:document.getElementById('title').value.trim(),body,
  color:COLORS[Math.floor(Math.random()*COLORS.length)],date:new Date().toLocaleDateString('en-IN')});
 document.getElementById('title').value='';document.getElementById('body').value='';save()};
document.getElementById('search').oninput=render;render();
