let tx=JSON.parse(localStorage.getItem('expenses')||'[]');
const fmt=n=>'₹'+Math.abs(n).toLocaleString('en-IN');
function render(){const bal=tx.reduce((s,t)=>s+t.amt,0),inc=tx.filter(t=>t.amt>0).reduce((s,t)=>s+t.amt,0),
 exp=tx.filter(t=>t.amt<0).reduce((s,t)=>s+t.amt,0);
 document.getElementById('bal').textContent=(bal<0?'-':'')+fmt(bal);
 document.getElementById('inc').textContent=fmt(inc);document.getElementById('exp').textContent=fmt(exp);
 const list=document.getElementById('list');list.innerHTML='';
 tx.forEach((t,idx)=>{const li=document.createElement('li');
  li.innerHTML=`<span></span><span style="color:${t.amt<0?'#f87171':'#4ade80'}">${t.amt<0?'-':'+'}${fmt(t.amt)} <button class="ghost">✕</button></span>`;
  li.querySelector('span').textContent=`${t.desc} · ${t.cat}`;
  li.querySelector('button').onclick=()=>{tx.splice(idx,1);save()};list.appendChild(li)});
 const byCat={};tx.filter(t=>t.amt<0).forEach(t=>byCat[t.cat]=(byCat[t.cat]||0)-t.amt);
 document.getElementById('breakdown').textContent=Object.keys(byCat).length?'Spending by category: '+
  Object.entries(byCat).map(([k,v])=>`${k} ${fmt(v)}`).join(' · '):''}
function save(){localStorage.setItem('expenses',JSON.stringify(tx));render()}
document.getElementById('add').onclick=()=>{const desc=document.getElementById('desc').value.trim(),
 amt=parseFloat(document.getElementById('amt').value);if(!desc||!(amt>0)){alert('Enter a description and a positive amount');return}
 tx.unshift({desc,amt:amt*+document.getElementById('type').value,cat:document.getElementById('cat').value});
 document.getElementById('desc').value='';document.getElementById('amt').value='';save()};render();
