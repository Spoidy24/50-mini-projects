const BANK=[
['Which data structure uses LIFO?',['Queue','Stack','Heap','Graph'],1],
['Time complexity of binary search?',['O(n)','O(log n)','O(n²)','O(1)'],1],
['Which keyword creates a class in Java?',['struct','def','class','object'],2],
['HTML stands for?',['HyperText Markup Language','HighText Machine Language','Hyperlink Text Mode Language','None'],0],
['Which is NOT a primitive in Java?',['int','boolean','String','char'],2],
['2 in binary is?',['10','11','01','20'],0],
['Which sorting is O(n log n) average?',['Bubble','Insertion','Merge sort','Selection'],2],
['CSS property for text colour?',['font','color','text-style','bg'],1],
['A byte has how many bits?',['4','8','16','32'],1],
['Which protocol secures web traffic?',['FTP','SMTP','HTTPS','DHCP'],2]];
let qs=[],i=0,score=0;
const shuffle=a=>{for(let j=a.length-1;j>0;j--){const k=Math.floor(Math.random()*(j+1));[a[j],a[k]]=[a[k],a[j]]}return a};
function start(){qs=shuffle([...BANK]);i=0;score=0;document.getElementById('restart').style.display='none';show()}
function show(){const[q,opts]=qs[i];document.getElementById('q').textContent=q;
 document.getElementById('prog').textContent=`Question ${i+1} / ${qs.length} · Score ${score}`;
 document.getElementById('bar').style.width=(i/qs.length*100)+'%';document.getElementById('msg').textContent='';
 document.getElementById('next').style.display='none';const box=document.getElementById('opts');box.innerHTML='';
 shuffle(opts.map((t,idx)=>[t,idx])).forEach(([t,idx])=>{const b=document.createElement('button');b.className='ghost';b.textContent=t;
  b.onclick=()=>{const correct=idx===qs[i][2];if(correct)score++;b.style.background=correct?'#16a34a':'#dc2626';
   document.getElementById('msg').textContent=correct?'✅ Correct!':'❌ Answer: '+qs[i][1][qs[i][2]];
   box.querySelectorAll('button').forEach(x=>x.disabled=true);document.getElementById('next').style.display='block'};box.appendChild(b)})}
document.getElementById('next').onclick=()=>{i++;if(i<qs.length)show();else{
 document.getElementById('q').textContent=`🏁 You scored ${score}/${qs.length}`;
 document.getElementById('opts').innerHTML='';document.getElementById('bar').style.width='100%';
 document.getElementById('msg').textContent=score>=8?'Outstanding!':score>=5?'Good job — keep practising.':'Keep going, you will get there!';
 document.getElementById('next').style.display='none';document.getElementById('restart').style.display='block'}};
document.getElementById('restart').onclick=start;start();
