const UNITS={length:{Metre:1,Kilometre:1000,Centimetre:.01,Millimetre:.001,Mile:1609.344,Foot:.3048,Inch:.0254},
 weight:{Kilogram:1,Gram:.001,Tonne:1000,Pound:.453592,Ounce:.0283495},
 data:{Byte:1,Kilobyte:1024,Megabyte:1024**2,Gigabyte:1024**3,Terabyte:1024**4},
 temp:{Celsius:'C',Fahrenheit:'F',Kelvin:'K'}};
const cat=document.getElementById('cat'),from=document.getElementById('from'),to=document.getElementById('to');
function fill(){const names=Object.keys(UNITS[cat.value]);
 [from,to].forEach(sel=>{sel.innerHTML='';names.forEach(n=>{const o=document.createElement('option');
  o.textContent=n;sel.appendChild(o)})});to.selectedIndex=Math.min(1,names.length-1);convert()}
function convert(){const v=parseFloat(document.getElementById('val').value);let r;
 if(isNaN(v)){document.getElementById('out').textContent='—';return}
 if(cat.value==='temp'){const c=from.value==='Celsius'?v:from.value==='Fahrenheit'?(v-32)*5/9:v-273.15;
  r=to.value==='Celsius'?c:to.value==='Fahrenheit'?c*9/5+32:c+273.15}
 else r=v*UNITS[cat.value][from.value]/UNITS[cat.value][to.value];
 document.getElementById('out').textContent=`${v} ${from.value} = ${(+r.toPrecision(8)).toLocaleString('en-IN')} ${to.value}`}
cat.onchange=fill;from.onchange=convert;to.onchange=convert;
document.getElementById('val').oninput=convert;
document.getElementById('swap').onclick=()=>{[from.value,to.value]=[to.value,from.value];convert()};fill();
