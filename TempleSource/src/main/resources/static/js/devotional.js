document.addEventListener('DOMContentLoaded', function () {

    // Smooth scroll for anchor links
    document.querySelectorAll('a[href^="#"]').forEach(function (anchor) {
        anchor.addEventListener('click', function (e) {
            var target = document.querySelector(this.getAttribute('href'));
            if (target) {
                e.preventDefault();
                target.scrollIntoView({ behavior: 'smooth', block: 'start' });
                // Close mobile nav if open
                var nav = document.getElementById('mainNav');
                if (nav && nav.classList.contains('show')) {
                    new bootstrap.Collapse(nav).hide();
                }
            }
        });
    });

    // Highlight active nav link based on scroll position
    var sections = document.querySelectorAll('section[id]');
    var navLinks = document.querySelectorAll('.navbar-nav .nav-link');

    function onScroll() {
        var scrollPos = window.scrollY + 80;
        sections.forEach(function (section) {
            if (scrollPos >= section.offsetTop &&
                scrollPos < section.offsetTop + section.offsetHeight) {
                navLinks.forEach(function (link) {
                    link.classList.remove('active');
                    if (link.getAttribute('href') === '#' + section.id) {
                        link.classList.add('active');
                    }
                });
            }
        });
    }

    window.addEventListener('scroll', onScroll);

    // Animate stat numbers on first view
    var counters = document.querySelectorAll('.stat-number');
    var animated = false;

    function animateCounters() {
        if (animated) return;
        var statsSection = document.querySelector('.stats-section');
        if (!statsSection) return;
        var rect = statsSection.getBoundingClientRect();
        if (rect.top < window.innerHeight - 80) {
            animated = true;
            counters.forEach(function (el) {
                var raw = el.textContent.replace(/[^0-9]/g, '');
                if (!raw) return;
                var target = parseInt(raw, 10);
                var suffix = el.textContent.replace(raw, '');
                var start = 0;
                var step = Math.ceil(target / 60);
                var timer = setInterval(function () {
                    start = Math.min(start + step, target);
                    el.textContent = start.toLocaleString() + suffix;
                    if (start >= target) clearInterval(timer);
                }, 25);
            });
        }
    }

    window.addEventListener('scroll', animateCounters);
    animateCounters(); // run once on load in case already visible
});