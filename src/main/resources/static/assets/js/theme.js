const toggleBtn = document.getElementById('toggleSidebar');
const texts = document.querySelectorAll('.sidebar-text');
const menuTitle = document.getElementById('menuTitle');
const icon = document.getElementById('iconToggle');
const sidebar = document.getElementById('sidebar');

// Carregar estado do localStorage
let collapsed = localStorage.getItem('sidebarCollapsed') === 'true';

// Aplicar estado inicial
if (collapsed) {
    sidebar.classList.add('collapsed');
    texts.forEach(el => el.classList.add('d-none'));
    menuTitle.classList.add('d-none');
    icon.classList.remove('bi-chevron-left');
    icon.classList.add('bi-chevron-right');
}

toggleBtn.addEventListener('click', () => {
    collapsed = !collapsed;

    sidebar.classList.toggle('collapsed');

    texts.forEach(el => el.classList.toggle('d-none'));
    menuTitle.classList.toggle('d-none');

    // Salvar estado no localStorage
    localStorage.setItem('sidebarCollapsed', collapsed);

    if (collapsed) {
        icon.classList.remove('bi-chevron-left');
        icon.classList.add('bi-chevron-right');
    } else {
        icon.classList.remove('bi-chevron-right');
        icon.classList.add('bi-chevron-left');
    }
});

// Seleciona todos os links do menu
const currentPath = window.location.pathname;

let matched = false;

// 1. Primeiro: match exato
document.querySelectorAll(".nav-link").forEach((link) => {
    const href = link.getAttribute("href");

    if (href === currentPath) {
        link.classList.add("active");
        matched = true;
    }
});

// 2. Se não encontrou, usa o pai
if (!matched) {
    const segments = currentPath.split("/").filter(Boolean);
    const basePath = segments.length ? "/" + segments[0] : "/";

    document.querySelectorAll(".nav-link").forEach((link) => {
        const href = link.getAttribute("href");

        if (href === basePath) {
            link.classList.add("active");
        }
    });
}

function getPreferredTheme() {
    return window.matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light';
}

function highlightThemeButton(theme) {
    document.querySelectorAll('button[data-theme]').forEach(button => {
        button.classList.toggle('active', button.dataset.theme === theme);
    });
}

function updateThemeDisplay(theme) {
    const themeIcon = document.getElementById('themeIcon');
    const themeLabel = document.getElementById('themeLabel');

    if (!themeIcon || !themeLabel) return;

    if (theme === 'dark') {
        themeIcon.className = 'bi bi-moon-fill fs-5';
        themeLabel.textContent = 'Escuro';
    } else if (theme === 'light') {
        themeIcon.className = 'bi bi-sun-fill fs-5';
        themeLabel.textContent = 'Claro';
    } else {
        themeIcon.className = 'bi bi-circle-half fs-5';
        themeLabel.textContent = 'Automático';
    }
}

function applyTheme(theme) {
    const chosenTheme = theme === 'auto' ? getPreferredTheme() : theme;
    document.documentElement.setAttribute('data-bs-theme', chosenTheme);
    highlightThemeButton(theme);
    updateThemeDisplay(theme);
}

function saveTheme(theme) {
    localStorage.setItem('campanhagovTheme', theme);
    applyTheme(theme);
}

function loadTheme() {
    const theme = localStorage.getItem('campanhagovTheme') || 'auto';
    applyTheme(theme);
}

document.querySelectorAll('button[data-theme]').forEach(button => {
    button.addEventListener('click', () => saveTheme(button.dataset.theme));
});

const themeMedia = window.matchMedia('(prefers-color-scheme: dark)');
if (themeMedia.addEventListener) {
    themeMedia.addEventListener('change', () => {
        if (localStorage.getItem('campanhagovTheme') === 'auto') {
            applyTheme('auto');
        }
    });
}

loadTheme();

// Initialize tooltips
const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
const tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
    return new bootstrap.Tooltip(tooltipTriggerEl);
});

// Loading functionality
window.addEventListener('load', function () {
    const loadingOverlay = document.getElementById('loadingOverlay');
    if (loadingOverlay) {
        loadingOverlay.classList.add('hidden');
        setTimeout(() => {
            loadingOverlay.style.display = 'none';
        }, 300); // Match transition duration
    }
});