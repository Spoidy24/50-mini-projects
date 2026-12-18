const sets={upper:'ABCDEFGHIJKLMNOPQRSTUVWXYZ',lower:'abcdefghijklmnopqrstuvwxyz',nums:'0123456789',syms:'!@#$%^&*()-_=+[]{}<>?'};
function gen(){let pool='';for(const k in sets)if(document.getElementById(k).checked)pool+=sets[k];
 if(!pool){alert('Pick at least one character type');return}
 const len=+document.getElementById('len').value,arr=new Uint32Array(len);crypto.getRandomValues(arr);
 const pw=[...arr].map(n=>pool[n%pool.length]).join('');document.getElementById('out').value=pw;
 const bits=Math.round(len*Math.log2(pool.length)),pct=Math.min(100,bits);
 document.getElementById('meter').style.width=pct+'%';
 document.getElementById('meter').style.background=bits<50?'#ef4444':bits<80?'#f59e0b':'#22c55e';
 document.getElementById('strength').textContent=`~${bits} bits of entropy — ${bits<50?'Weak':bits<80?'Good':'Excellent'}`}
document.getElementById('gen').onclick=gen;
document.getElementById('len').oninput=e=>{document.getElementById('lenVal').textContent=e.target.value;gen()};
document.querySelectorAll('input[type=checkbox]').forEach(c=>c.onchange=gen);
document.getElementById('copy').onclick=async e=>{await navigator.clipboard.writeText(document.getElementById('out').value);e.target.textContent='Copied!';setTimeout(()=>e.target.textContent='Copy',1200)};gen();
