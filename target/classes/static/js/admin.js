/* 管理端公共JS */
const ADMIN_API = '/huafu-shop/api/admin';

async function adminRequest(url, options = {}) {
    const token = localStorage.getItem('adminToken');
    const headers = { 'Content-Type': 'application/json' };
    if (token) headers['Authorization'] = 'Bearer ' + token;
    try {
        const res = await fetch(ADMIN_API + url, { ...options, headers: { ...headers, ...options.headers } });
        const data = await res.json();
        if (data.code === 401) {
            localStorage.removeItem('adminToken');
            window.location.href = '../login.html';
            throw new Error(data.message);
        }
        return data;
    } catch (e) {
        if (!e.message.includes('token')) showToast(e.message || '网络错误', 'error');
        throw e;
    }
}

async function adminGet(url) { return adminRequest(url); }
async function adminPost(url, body) { return adminRequest(url, { method: 'POST', body: JSON.stringify(body) }); }
async function adminPut(url, body) { return adminRequest(url, { method: 'PUT', body: JSON.stringify(body) }); }
async function adminDel(url) { return adminRequest(url, { method: 'DELETE' }); }

function adminCheckLogin() {
    if (!localStorage.getItem('adminToken')) {
        window.location.href = '../login.html';
        return false;
    }
    return true;
}

function adminLogout() {
    localStorage.removeItem('adminToken');
    localStorage.removeItem('adminInfo');
    window.location.href = '../login.html';
}

function adminRenderPagination(containerId, total, current, size, callback) {
    const container = document.getElementById(containerId);
    if (!container) return;
    const totalPages = Math.ceil(total / size);
    let html = '';
    html += '<button ' + (current <= 1 ? 'disabled' : '') + ' onclick="' + callback + '(' + (current - 1) + ')">上一页</button>';
    html += '<span style="padding:0 15px">第 ' + current + ' / ' + totalPages + ' 页，共 ' + total + ' 条</span>';
    html += '<button ' + (current >= totalPages ? 'disabled' : '') + ' onclick="' + callback + '(' + (current + 1) + ')">下一页</button>';
    container.innerHTML = html;
}

// 管理端Toast
function showToast(message, type = 'success') {
    const toast = document.createElement('div');
    toast.className = 'toast toast-' + type;
    toast.textContent = message;
    toast.style.cssText = 'position:fixed;top:20px;right:20px;padding:12px 24px;border-radius:8px;color:#fff;font-size:14px;z-index:3000;background:' + (type === 'success' ? '#4CAF50' : type === 'error' ? '#f44336' : '#ff9800');
    document.body.appendChild(toast);
    setTimeout(() => toast.remove(), 3000);
}

// 管理端侧边栏公共样式
function renderAdminLayout(activeMenu) {
    document.querySelector('.admin-layout').innerHTML = `
        <div class="admin-sidebar">
            <div class="admin-logo">华福超市管理系统</div>
            <div class="admin-menu">
                <a href="index.html" ${activeMenu === 'dashboard' ? 'class="active"' : ''}>系统首页</a>
                <a href="users.html" ${activeMenu === 'users' ? 'class="active"' : ''}>用户管理</a>
                <a href="categories.html" ${activeMenu === 'categories' ? 'class="active"' : ''}>商品分类管理</a>
                <a href="products.html" ${activeMenu === 'products' ? 'class="active"' : ''}>商品信息管理</a>
                <a href="orders.html" ${activeMenu === 'orders' ? 'class="active"' : ''}>订单管理</a>
                <a href="comments.html" ${activeMenu === 'comments' ? 'class="active"' : ''}>商品评价管理</a>
                <a href="banners.html" ${activeMenu === 'banners' ? 'class="active"' : ''}>轮播图管理</a>
                <a href="news.html" ${activeMenu === 'news' ? 'class="active"' : ''}>商品资讯管理</a>
                <a href="service.html" ${activeMenu === 'service' ? 'class="active"' : ''}>客服管理</a>
            </div>
        </div>
        <div class="admin-main">
            <div class="admin-topbar">
                <span id="adminInfo"></span>
                <a href="javascript:adminLogout()" style="font-size:13px">退出登录</a>
            </div>
            <div class="admin-content" id="adminContent"></div>
        </div>`;
    const adminInfo = localStorage.getItem('adminInfo');
    if (adminInfo) {
        const info = JSON.parse(adminInfo);
        document.getElementById('adminInfo').textContent = '管理员: ' + (info.realName || info.username);
    }
}
