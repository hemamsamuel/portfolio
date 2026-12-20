// ---------- Typing effect in the hero ----------
const words = [
                  "Designer at heart, engineer by training.",
                  "From Addis Ababa to Chicago."
              ];
const typed = document.getElementById("typed");
let wordIndex = 0;
let charIndex = 0;
let deleting = false;

function type() {
    const word = words[wordIndex];
    typed.textContent = word.substring(0, charIndex);

    if (!deleting && charIndex < word.length) {
        charIndex++;
        setTimeout(type, 80);
    } else if (!deleting) {
        deleting = true;
        setTimeout(type, 1500);
    } else if (charIndex > 0) {
        charIndex--;
        setTimeout(type, 40);
    } else {
        deleting = false;
        wordIndex = (wordIndex + 1) % words.length;
        setTimeout(type, 300);
    }
}

type();

// ---------- Numbers that count up ----------
function countUp(el) {
    const target = parseFloat(el.dataset.target);
    const decimals = parseInt(el.dataset.decimals || "0");
    const suffix = el.dataset.suffix || "";
    const start = performance.now();

    function tick(now) {
        const progress = Math.min((now - start) / 1500, 1);
        const eased = 1 - Math.pow(1 - progress, 3);
        el.textContent = (target * eased).toFixed(decimals) + suffix;
        if (progress < 1) {
            requestAnimationFrame(tick);
        }
    }

    requestAnimationFrame(tick);
}

// ---------- Fade sections in as you scroll ----------
const observer = new IntersectionObserver((entries) => {
    entries.forEach((entry) => {
        if (entry.isIntersecting) {
            entry.target.classList.add("show");
            entry.target.querySelectorAll("[data-target]").forEach(countUp);
            observer.unobserve(entry.target);
        }
    });
}, { threshold: 0.15 });

document.querySelectorAll(".reveal").forEach((el) => observer.observe(el));