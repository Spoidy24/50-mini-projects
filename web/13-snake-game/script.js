const cv=document.getElementById('cv'),ctx=cv.getContext('2d'),N=20,S=cv.width/N;
let snake,dir,nextDir,food,score,timer,speed;
function placeFood(){do{food={x:Math.floor(Math.random()*N),y:Math.floor(Math.random()*N)}}
 while(snake.some(s=>s.x===food.x&&s.y===food.y))}
function start(){snake=[{x:10,y:10}];dir=nextDir={x:1,y:0};score=0;speed=140;placeFood();
 document.getElementById('score').textContent=0;
 document.getElementById('high').textContent=localStorage.getItem('snakeHigh')||0;
 document.getElementById('msg').textContent='Use arrow keys / WASD';clearInterval(timer);
 timer=setInterval(step,speed);draw()}
function step(){dir=nextDir;const head={x:snake[0].x+dir.x,y:snake[0].y+dir.y};
 if(head.x<0||head.y<0||head.x>=N||head.y>=N||snake.some(s=>s.x===head.x&&s.y===head.y)){
  clearInterval(timer);document.getElementById('msg').textContent='💀 Game over! Score '+score;
  if(score>+(localStorage.getItem('snakeHigh')||0))localStorage.setItem('snakeHigh',score);
  document.getElementById('high').textContent=localStorage.getItem('snakeHigh');return}
 snake.unshift(head);
 if(head.x===food.x&&head.y===food.y){score+=10;document.getElementById('score').textContent=score;
  placeFood();if(speed>70){speed-=4;clearInterval(timer);timer=setInterval(step,speed)}}
 else snake.pop();draw()}
function draw(){ctx.fillStyle='#0b1220';ctx.fillRect(0,0,cv.width,cv.height);
 ctx.fillStyle='#f43f5e';ctx.beginPath();ctx.arc(food.x*S+S/2,food.y*S+S/2,S/2-2,0,7);ctx.fill();
 snake.forEach((s,idx)=>{ctx.fillStyle=idx===0?'#a3e635':'#65a30d';
  ctx.fillRect(s.x*S+1,s.y*S+1,S-2,S-2)})}
const DIRS={up:{x:0,y:-1},down:{x:0,y:1},left:{x:-1,y:0},right:{x:1,y:0}};
function setDir(name){const d=DIRS[name];if(d&&(d.x!==-dir.x||d.y!==-dir.y))nextDir=d}
document.addEventListener('keydown',e=>{const m={ArrowUp:'up',w:'up',ArrowDown:'down',s:'down',
 ArrowLeft:'left',a:'left',ArrowRight:'right',d:'right'};
 if(m[e.key]){e.preventDefault();setDir(m[e.key])}});
document.querySelectorAll('[data-d]').forEach(b=>b.onclick=()=>setDir(b.dataset.d));
document.getElementById('restart').onclick=start;start();
