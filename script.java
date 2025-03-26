document.addEventListener("DOMContentLoaded", function() {
  // ایجاد ذرات متحرک در پس‌زمینه
  createParticles();
  
  // افکت‌های آیکون‌ها
  const icons = document.querySelectorAll('.icon');
  
  // افکت پالس دوره‌ای
  setInterval(() => {
    icons.forEach((icon, index) => {
      setTimeout(() => {
        icon.classList.add('pulse');
        setTimeout(() => {
          icon.classList.remove('pulse');
        }, 1000);
      }, index * 200);
    });
  }, 5000);

  // افکت دنباله موس
  createMouseTrail();
});

function createParticles() {
  const particlesContainer = document.querySelector('.particles');
  const particleCount = 50;

  for (let i = 0; i < particleCount; i++) {
    const particle = document.createElement('div');
    particle.className = 'particle';
    particle.style.cssText = `
      position: absolute;
      width: ${Math.random() * 3 + 1}px;
      height: ${Math.random() * 3 + 1}px;
      background: rgba(255, 255, 255, 0.5);
      border-radius: 50%;
      left: ${Math.random() * 100}vw;
      top: ${Math.random() * 100}vh;
      animation: particleFloat ${Math.random() * 3 + 2}s linear infinite;
    `;
    particlesContainer.appendChild(particle);
  }
}

function createMouseTrail() {
  const trailCount = 20;
  const trails = [];

  for (let i = 0; i < trailCount; i++) {
    const trail = document.createElement('div');
    trail.className = 'mouse-trail';
    trail.style.cssText = `
      width: ${20 - i * 0.5}px;
      height: ${20 - i * 0.5}px;
      background: rgba(255, 255, 255, ${0.3 - i * 0.01});
      border-radius: 50%;
      position: fixed;
      pointer-events: none;
    `;
    document.body.appendChild(trail);
    trails.push({ element: trail, x: 0, y: 0 });
  }

  let mouseX = 0;
  let mouseY = 0;

  document.addEventListener('mousemove', (e) => {
    mouseX = e.clientX;
    mouseY = e.clientY;
  });

  function updateTrails() {
    trails.forEach((trail, index) => {
      const nextTrail = trails[index + 1];
      const targetX = nextTrail ? nextTrail.x : mouseX;
      const targetY = nextTrail ? nextTrail.y : mouseY;
      
      trail.x += (targetX - trail.x) * 0.2;
      trail.y += (targetY - trail.y) * 0.2;
      
      trail.element.style.transform = `translate(${trail.x}px, ${trail.y}px)`;
    });
    requestAnimationFrame(updateTrails);
  }

  updateTrails();
}

// اضافه کردن استایل انیمیشن ذرات
const style = document.createElement('style');
style.textContent = `
  @keyframes particleFloat {
    0% {
      transform: translateY(0) rotate(0deg);
    }
    100% {
      transform: translateY(-100vh) rotate(360deg);
    }
  }
`;
document.head.appendChild(style);
