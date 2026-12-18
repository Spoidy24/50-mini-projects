let tasks=JSON.parse(localStorage.getItem('todos')||'[]'),filter='all';
const list=document.getElementById('list'),inp=document.getElementById('inp');
function save(){localStorage.setItem('todos',JSON.stringify(tasks))}
function render(){list.innerHTML='';tasks.filter(t=>filter==='all'||(filter==='done')===t.done).forEach(t=>{
 const li=document.createElement('li');li.innerHTML=`<span class="${t.done?'done':''}"></span><span><button class="ghost">✓</button> <button class="ghost">✕</button></span>`;
 li.querySelector('span').textContent=t.text;const[done,del]=li.querySelectorAll('button');
 done.onclick=()=>{t.done=!t.done;save();render()};del.onclick=()=>{tasks=tasks.filter(x=>x!==t);save();render()};list.appendChild(li)});
 document.getElementById('count').textContent=tasks.filter(t=>!t.done).length+' remaining';}
function add(){if(!inp.value.trim())return;tasks.push({text:inp.value.trim(),done:false});inp.value='';save();render()}
document.getElementById('add').onclick=add;inp.onkeydown=e=>{if(e.key==='Enter')add()};
document.querySelectorAll('[data-f]').forEach(b=>b.onclick=()=>{filter=b.dataset.f;render()});render();
