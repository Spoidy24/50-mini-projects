let total=1500,left=total,timer=null,done=+(localStorage.getItem('pomo')||0);
const time=document.getElementById('time'),ring=document.getElementById('ring'),C=2*Math.PI*90;
ring.style.strokeDasharray=C;
function render(){time.textContent=String(Math.floor(left/60)).padStart(2,'0')+':'+String(left%60).padStart(2,'0');
 ring.style.strokeDashoffset=C*(1-left/total);document.getElementById('sessions').textContent='Completed focus sessions: '+done}
function beep(){const ctx=new (window.AudioContext||window.webkitAudioContext)(),o=ctx.createOscillator(),g=ctx.createGain();
 o.connect(g);g.connect(ctx.destination);o.frequency.value=880;g.gain.setValueAtTime(.2,ctx.currentTime);
 g.gain.exponentialRampToValueAtTime(.001,ctx.currentTime+.8);o.start();o.stop(ctx.currentTime+.8)}
document.querySelectorAll('[data-m]').forEach(b=>b.onclick=()=>{clearInterval(timer);timer=null;total=left=+b.dataset.m*60;
 document.getElementById('toggle').textContent='Start';render()});
document.getElementById('toggle').onclick=e=>{if(timer){clearInterval(timer);timer=null;e.target.textContent='Resume';return}
 e.target.textContent='Pause';timer=setInterval(()=>{left--;if(left<=0){clearInterval(timer);timer=null;left=0;beep();
 if(total===1500){done++;localStorage.setItem('pomo',done)}e.target.textContent='Start'}render()},1000)};
document.getElementById('reset').onclick=()=>{clearInterval(timer);timer=null;left=total;document.getElementById('toggle').textContent='Start';render()};render();
