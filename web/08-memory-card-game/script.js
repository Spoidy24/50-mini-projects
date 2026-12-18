const EMOJI=['🚀','🎸','⚽','🍕','🐼','🌈','🎮','📚'];let open=[],matched=0,moves=0,lock=false,secs=0,timer=null;
function start(){open=[];matched=0;moves=0;secs=0;clearInterval(timer);timer=setInterval(()=>{secs++;
 document.getElementById('time').textContent=secs+'s'},1000);
 document.getElementById('moves').textContent=0;document.getElementById('pairs').textContent='0/8';
 document.getElementById('msg').textContent='';const deck=[...EMOJI,...EMOJI].sort(()=>Math.random()-.5);
 const board=document.getElementById('board');board.innerHTML='';
 deck.forEach(e=>{const b=document.createElement('button');b.className='ghost';b.textContent='?';
  b.style.cssText='font-size:2rem;height:80px';b.dataset.emoji=e;
  b.onclick=()=>flip(b);board.appendChild(b)})}
function flip(b){if(lock||b.disabled||open.includes(b))return;b.textContent=b.dataset.emoji;open.push(b);
 if(open.length<2)return;moves++;document.getElementById('moves').textContent=moves;lock=true;
 const[a,c]=open;
 if(a.dataset.emoji===c.dataset.emoji){a.disabled=c.disabled=true;a.style.background=c.style.background='#166534';
  matched++;open=[];lock=false;document.getElementById('pairs').textContent=matched+'/8';
  if(matched===8){clearInterval(timer);document.getElementById('msg').textContent=
   `🎉 You won in ${moves} moves and ${secs}s!`}}
 else setTimeout(()=>{a.textContent=c.textContent='?';open=[];lock=false},700)}
document.getElementById('reset').onclick=start;start();
