let colours=[null,null,null,null,null],locked=[false,false,false,false,false];
function hslToHex(h,s,l){s/=100;l/=100;const k=n=>(n+h/30)%12,a=s*Math.min(l,1-l),
 f=n=>l-a*Math.max(-1,Math.min(k(n)-3,Math.min(9-k(n),1)));
 return '#'+[f(0),f(8),f(4)].map(v=>Math.round(v*255).toString(16).padStart(2,'0')).join('').toUpperCase()}
function generate(){const base=Math.random()*360,offsets=[0,30,60,180,210];
 colours=colours.map((c,idx)=>locked[idx]&&c?c:
  hslToHex((base+offsets[idx]+Math.random()*20)%360,65+Math.random()*25,45+Math.random()*20));render()}
function render(){const box=document.getElementById('palette');box.innerHTML='';
 colours.forEach((hex,idx)=>{const div=document.createElement('div');
  div.style.cssText=`background:${hex};height:220px;border-radius:14px;display:flex;flex-direction:column;
   align-items:center;justify-content:flex-end;padding:12px;cursor:pointer;color:#fff;
   text-shadow:0 1px 4px rgba(0,0,0,.6);font-weight:700`;
  div.innerHTML=`<span>${hex}</span>`;
  const lock=document.createElement('button');lock.className='ghost';
  lock.textContent=locked[idx]?'🔒':'🔓';lock.style.marginTop='8px';
  lock.onclick=e=>{e.stopPropagation();locked[idx]=!locked[idx];render()};
  div.appendChild(lock);
  div.onclick=async()=>{await navigator.clipboard.writeText(hex);
   div.querySelector('span').textContent='Copied!';
   setTimeout(()=>div.querySelector('span').textContent=hex,900)};
  box.appendChild(div)})}
document.getElementById('gen').onclick=generate;
document.addEventListener('keydown',e=>{if(e.code==='Space'&&e.target===document.body){
 e.preventDefault();generate()}});generate();
