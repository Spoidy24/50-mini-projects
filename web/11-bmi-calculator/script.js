function calc(){const h=+document.getElementById('h').value,w=+document.getElementById('w').value;
 document.getElementById('hVal').textContent=h;document.getElementById('wVal').textContent=w;
 const m=h/100,bmi=w/(m*m);document.getElementById('bmi').textContent=bmi.toFixed(1);
 const[cat,col]=bmi<18.5?['Underweight','#38bdf8']:bmi<25?['Healthy ✅','#22c55e']:
  bmi<30?['Overweight','#f59e0b']:['Obese','#ef4444'];
 const el=document.getElementById('cat');el.textContent=cat;el.style.color=col;
 document.getElementById('marker').style.left=Math.min(98,Math.max(0,(bmi-14)/24*100))+'%';
 document.getElementById('range').textContent=
  `Healthy weight for ${h} cm: ${(18.5*m*m).toFixed(1)}–${(24.9*m*m).toFixed(1)} kg`}
document.getElementById('h').oninput=calc;document.getElementById('w').oninput=calc;calc();
