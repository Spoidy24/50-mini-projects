let cur='0',prev=null,op=null,fresh=true;const disp=document.getElementById('disp'),hist=document.getElementById('hist');
const keys=['C','⌫','%','÷','7','8','9','×','4','5','6','−','1','2','3','+','±','0','.','='];
function show(){disp.textContent=cur}
function calc(a,b,o){return o==='+'?a+b:o==='−'?a-b:o==='×'?a*b:o==='÷'?(b===0?NaN:a/b):a}
function press(k){if(/\d/.test(k)){cur=fresh||cur==='0'?k:cur+k;fresh=false}
 else if(k==='.'){if(fresh){cur='0.';fresh=false}else if(!cur.includes('.'))cur+='.'}
 else if(k==='C'){cur='0';prev=null;op=null}
 else if(k==='⌫')cur=cur.length>1?cur.slice(0,-1):'0';
 else if(k==='±')cur=String(-parseFloat(cur));
 else if(k==='%')cur=String(parseFloat(cur)/100);
 else if(k==='='){if(prev!==null&&op){const r=calc(prev,parseFloat(cur),op);const li=document.createElement('li');li.textContent=`${prev} ${op} ${cur} = ${r}`;hist.prepend(li);cur=String(Math.round(r*1e10)/1e10);prev=null;op=null;fresh=true}}
 else{if(prev!==null&&op&&!fresh)cur=String(calc(prev,parseFloat(cur),op));prev=parseFloat(cur);op=k;fresh=true}show()}
keys.forEach(k=>{const b=document.createElement('button');b.textContent=k;if('÷×−+='.includes(k)){}else b.className='ghost';b.onclick=()=>press(k);document.getElementById('keys').appendChild(b)});
document.addEventListener('keydown',e=>{const m={'/':'÷','*':'×','-':'−','+':'+','Enter':'=','=':'=','Escape':'C','Backspace':'⌫','%':'%','.':'.'};
 if(/\d/.test(e.key))press(e.key);else if(m[e.key]){e.preventDefault();press(m[e.key])}});show();
