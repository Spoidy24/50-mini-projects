const DATA={
 'Sambalpur':{t:31,cond:'☀️ Sunny',hum:48,wind:12,aqi:86,week:[31,32,30,29,31,33,32]},
 'Patna':{t:28,cond:'🌫️ Hazy',hum:62,wind:8,aqi:172,week:[28,27,29,30,28,27,28]},
 'Delhi':{t:26,cond:'🌤️ Partly cloudy',hum:41,wind:14,aqi:210,week:[26,27,25,24,26,28,27]},
 'Mumbai':{t:32,cond:'🌦️ Light showers',hum:78,wind:20,aqi:95,week:[32,31,30,31,32,32,31]},
 'Bengaluru':{t:24,cond:'⛅ Pleasant',hum:55,wind:16,aqi:64,week:[24,25,24,23,24,25,25]}};
let fahrenheit=false;const sel=document.getElementById('city');
Object.keys(DATA).forEach(c=>{const o=document.createElement('option');o.textContent=c;sel.appendChild(o)});
const conv=t=>fahrenheit?Math.round(t*9/5+32)+'°F':t+'°C';
function render(){const d=DATA[sel.value];document.getElementById('temp').textContent=conv(d.t);
 document.getElementById('cond').textContent=`${sel.value} · ${d.cond}`;
 document.getElementById('stats').innerHTML=
  [['Humidity',d.hum+'%'],['Wind',d.wind+' km/h'],['AQI',d.aqi]].map(([k,v])=>
  `<div class="stat">${k}<b>${v}</b></div>`).join('');
 const days=['Mon','Tue','Wed','Thu','Fri','Sat','Sun'];
 document.getElementById('week').innerHTML=d.week.map((t,idx)=>
  `<div class="stat">${days[idx]}<b>${conv(t)}</b></div>`).join('')}
sel.onchange=render;document.getElementById('unit').onclick=e=>{fahrenheit=!fahrenheit;
 e.target.textContent=fahrenheit?'Show °C':'Show °F';render()};render();
