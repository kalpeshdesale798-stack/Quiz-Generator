// ============================================================
//  app.js — Senior Developer Universal Registry
// ============================================================

const Session = {
  get: () => JSON.parse(localStorage.getItem('cq_session')),
  set: (data) => localStorage.setItem('cq_session', JSON.stringify(data)),
  clear: () => localStorage.removeItem('cq_session')
};

function requireAuth(role) {
  const s = Session.get();
  if (!s) { window.location.href = '/index.html'; return; }
  if (role && s.role !== role) { window.location.href = s.role === 'TEACHER' ? '/pages/dashboard-teacher.html' : '/pages/dashboard-student.html'; }
}

function showLoader() { const el = document.getElementById('loading-overlay'); if (el) el.style.display = 'flex'; }
function hideLoader() { const el = document.getElementById('loading-overlay'); if (el) el.style.display = 'none'; }

// Context-Aware Universal Search
function initUniversalSearch(filterFn) {
  const searchInput = document.querySelector('.header-search input');
  if (!searchInput) return;

  searchInput.addEventListener('input', (e) => {
    const term = e.target.value.toLowerCase().trim();
    filterFn(term);
  });
}

// Global showToast (used on profile and other pages)
function showToast(message, type = 'info') {
  let container = document.getElementById('toast-container');
  if (!container) {
    container = document.createElement('div');
    container.id = 'toast-container';
    container.style.cssText = 'position:fixed;top:24px;right:24px;z-index:10000;display:flex;flex-direction:column;gap:10px;';
    document.body.appendChild(container);
  }
  const toast = document.createElement('div');
  const colors = { success: '#10b981', error: '#ef4444', info: '#6366f1' };
  const icons = { success: '✅', error: '❌', info: 'ℹ️' };
  toast.style.cssText = `padding:14px 24px;border-radius:14px;font-weight:600;font-size:0.9rem;display:flex;align-items:center;gap:10px;box-shadow:0 10px 30px rgba(0,0,0,0.12);background:${colors[type]||colors.info};color:white;animation:toastIn 0.4s cubic-bezier(0.4,0,0.2,1);max-width:380px;`;
  toast.innerHTML = `<span>${icons[type]||'ℹ️'}</span> ${message}`;
  container.appendChild(toast);
  setTimeout(() => { toast.style.opacity = '0'; toast.style.transform = 'translateX(50px)'; toast.style.transition = 'all 0.3s'; }, 2800);
  setTimeout(() => toast.remove(), 3200);
}

// Global Logouts
document.addEventListener('click', (e) => {
  if (e.target.hasAttribute('data-logout')) {
    Session.clear();
    window.location.href = '/index.html';
  }
});
