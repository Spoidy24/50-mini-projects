const PASSAGES=['The quick brown fox jumps over the lazy dog near the river bank.',
'Programming is the art of telling a computer exactly what you want it to do.',
'Practice every day and small improvements will compound into real skill over time.',
'Data structures and algorithms form the backbone of computer science interviews.'];
let target='',start=null,timer=null;
const inp=document.getElementById('inp');
function reset(){target=PASSAGES[Math.floor(Math.random()*PASSAGES.length)];inp.value='';start=null;clearInterval(timer);
 document.getElementById('wpm').textContent=0;document.getElementById('acc').textContent='100%';
 document.getElementById('time').textContent='0s';
 document.getElementById('best').textContent=localStorage.getItem('bestWpm')||0;paint()}
function paint(){document.getElementById('passage').innerHTML=[...target].map((c,idx)=>{
 const t=inp.value[idx];const col=t===undefined?'#94a3b8':t===c?'#4ade80':'#f87171';
 return `<span style="color:${col}">${c}</span>`}).join('')}
inp.oninput=()=>{if(!start){start=Date.now();timer=setInterval(tick,250)}paint();tick();
 if(inp.value.length>=target.length){clearInterval(timer);const w=+document.getElementById('wpm').textContent;
  if(w>+(localStorage.getItem('bestWpm')||0))localStorage.setItem('bestWpm',w);
  document.getElementById('best').textContent=localStorage.getItem('bestWpm')}};
function tick(){if(!start)return;const secs=(Date.now()-start)/1000;
 document.getElementById('time').textContent=Math.floor(secs)+'s';
 const typed=inp.value,correct=[...typed].filter((c,idx)=>c===target[idx]).length;
 document.getElementById('acc').textContent=(typed.length?Math.round(correct/typed.length*100):100)+'%';
 document.getElementById('wpm').textContent=secs>0?Math.round((correct/5)/(secs/60)):0}
document.getElementById('reset').onclick=reset;reset();
