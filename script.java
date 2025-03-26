// افزودن انیمیشن پالس دوره‌ای به آیکون‌ها
document.addEventListener("DOMContentLoaded", function() {
  const icons = document.querySelectorAll('.icon');
  setInterval(() => {
    icons.forEach(icon => {
      icon.classList.add('pulse');
      setTimeout(() => {
        icon.classList.remove('pulse');
      }, 1000);
    });
  }, 5000);
});
