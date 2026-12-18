let habits=JSON.parse(localStorage.getItem('habits')||'null')||
 [{name:'Code 1 hour',days:{}},{name:'Exercise',days:{}},{name:'Read 10 pages',days:{}}];
const DAYS=['Mon','Tue','Wed','Thu','Fri','Sat','Sun'];
function weekDates(){const now=new Date(),monday=new Date(now);
 monday.setDate(now.getDate()-((now.getDay()+6)%7));
 return DAYS.map((_,idx)=>{const d=new Date(monday);d.setDate(monday.getDate()+idx);
  return d.toISOString().slice(0,10)})}
function save(){localStorage.setItem('habits',JSON.stringify(habits));render()}
function render(){const dates=weekDates();let done=0,total=habits.length*7;
 let html='<table style="width:100%;border-collapse:collapse;text-align:center"><tr><th style="text-align:left">Habit</th>'+
  DAYS.map(d=>`<th>${d}</th>`).join('')+'<th></th></tr>';
 habits.forEach((h,hi)=>{html+=`<tr><td style="text-align:left;padding:8px"></td>`+
  dates.map(dt=>{const on=!!h.days[dt];if(on)done++;
   return `<td><button class="ghost" data-h="${hi}" data-d="${dt}" style="${on?'background:#16a34a':''}">${on?'✓':'·'}</button></td>`}).join('')+
  `<td><button class="ghost" data-del="${hi}">✕</button></td></tr>`});
 html+='</table>';const grid=document.getElementById('grid');grid.innerHTML=html;
 grid.querySelectorAll('td:first-child').forEach((td,idx)=>td.textContent=habits[idx].name);
 grid.querySelectorAll('[data-h]').forEach(b=>b.onclick=()=>{const h=habits[+b.dataset.h];
  h.days[b.dataset.d]=!h.days[b.dataset.d];save()});
 grid.querySelectorAll('[data-del]').forEach(b=>b.onclick=()=>{habits.splice(+b.dataset.del,1);save()});
 document.getElementById('summary').textContent=total?
  `This week: ${done}/${total} done (${Math.round(done/total*100)}%) ${done/total>=.8?'🔥 On fire!':''}`:''}
document.getElementById('add').onclick=()=>{const v=document.getElementById('inp').value.trim();
 if(!v)return;habits.push({name:v,days:{}});document.getElementById('inp').value='';save()};
document.getElementById('inp').onkeydown=e=>{if(e.key==='Enter')document.getElementById('add').click()};render();
