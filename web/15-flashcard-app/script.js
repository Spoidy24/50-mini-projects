const DEFAULT=[['What does CPU stand for?','Central Processing Unit'],
['Stack vs Queue?','Stack is LIFO, Queue is FIFO'],
['Big-O of bubble sort?','O(n²)'],
['What is a primary key?','A column that uniquely identifies each row in a table'],
['HTTP status 404 means?','Not Found'],
['In Java, == vs .equals()?','== compares references, .equals() compares content'],
['What is recursion?','A function that calls itself with a smaller input until a base case'],
['Binary of 10?','1010'],['What does RAM stand for?','Random Access Memory'],
['Git command to save a snapshot?','git commit'],
['Array vs Linked List?','Arrays: fast index access. Linked lists: fast insert/delete'],
['What is DNS?','Domain Name System — maps domain names to IP addresses']];
let deck=JSON.parse(localStorage.getItem('flashcards')||'null')||DEFAULT.map(([q,a])=>({q,a,known:false}));
let i=0,flipped=false;
function save(){localStorage.setItem('flashcards',JSON.stringify(deck))}
function show(){flipped=false;document.getElementById('inner').style.transform='';
 document.getElementById('front').textContent=deck[i].q;
 document.getElementById('back').textContent=deck[i].a;
 document.getElementById('pos').textContent=`Card ${i+1}/${deck.length}`;
 document.getElementById('known').textContent=deck.filter(c=>c.known).length+'/'+deck.length}
document.getElementById('card').onclick=()=>{flipped=!flipped;
 document.getElementById('inner').style.transform=flipped?'rotateY(180deg)':''};
document.getElementById('next').onclick=()=>{i=(i+1)%deck.length;show()};
document.getElementById('prev').onclick=()=>{i=(i-1+deck.length)%deck.length;show()};
document.getElementById('know').onclick=()=>{deck[i].known=true;save();i=(i+1)%deck.length;show()};
document.getElementById('shuffle').onclick=()=>{deck.sort(()=>Math.random()-.5);i=0;save();show()};
document.getElementById('add').onclick=()=>{const q=document.getElementById('q').value.trim(),
 a=document.getElementById('a').value.trim();if(!q||!a)return;
 deck.push({q,a,known:false});document.getElementById('q').value='';
 document.getElementById('a').value='';save();show()};show();
