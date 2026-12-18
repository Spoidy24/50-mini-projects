const cv=document.getElementById('cv'),ctx=cv.getContext('2d');let drawing=false,erasing=false,last=null;
ctx.fillStyle='#0b1220';ctx.fillRect(0,0,cv.width,cv.height);ctx.lineCap='round';ctx.lineJoin='round';
function pos(e){const r=cv.getBoundingClientRect();return{x:(e.clientX-r.left)*cv.width/r.width,
 y:(e.clientY-r.top)*cv.height/r.height}}
cv.addEventListener('pointerdown',e=>{drawing=true;last=pos(e);cv.setPointerCapture(e.pointerId)});
cv.addEventListener('pointermove',e=>{if(!drawing)return;const p=pos(e);
 ctx.strokeStyle=erasing?'#0b1220':document.getElementById('color').value;
 ctx.lineWidth=+document.getElementById('size').value;
 ctx.beginPath();ctx.moveTo(last.x,last.y);ctx.lineTo(p.x,p.y);ctx.stroke();last=p});
['pointerup','pointercancel'].forEach(ev=>cv.addEventListener(ev,()=>drawing=false));
document.getElementById('eraser').onclick=e=>{erasing=!erasing;e.target.textContent=erasing?'Brush':'Eraser'};
document.getElementById('clear').onclick=()=>{ctx.fillStyle='#0b1220';ctx.fillRect(0,0,cv.width,cv.height)};
document.getElementById('save').onclick=()=>{const a=document.createElement('a');
 a.download='drawing.png';a.href=cv.toDataURL('image/png');a.click()};
