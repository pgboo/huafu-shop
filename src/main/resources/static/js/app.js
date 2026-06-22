/* ============================================ */
/* 华福超市网上购物系统 - 公共JS工具 */
/* ============================================ */

const API_BASE = '/huafu-shop/api';

// 通用请求方法
async function request(url, options = {}) {
    const token = localStorage.getItem('token');
    const headers = { 'Content-Type': 'application/json' };
    if (token) headers['Authorization'] = 'Bearer ' + token;

    try {
        const res = await fetch(API_BASE + url, { ...options, headers: { ...headers, ...options.headers } });
        const data = await res.json();
        if (data.code === 401) {
            localStorage.removeItem('token');
            localStorage.removeItem('userInfo');
            if (confirm('登录已过期，请重新登录')) {
                window.location.href = '/huafu-shop/login.html';
            }
            throw new Error(data.message);
        }
        return data;
    } catch (e) {
        if (e.message !== '登录已过期，请重新登录' && !e.message.includes('token已过期')) {
            showToast(e.message || '网络错误', 'error');
        }
        throw e;
    }
}

async function get(url) { return request(url); }
async function post(url, body) { return request(url, { method: 'POST', body: JSON.stringify(body) }); }
async function put(url, body) { return request(url, { method: 'PUT', body: JSON.stringify(body) }); }
async function del(url) { return request(url, { method: 'DELETE' }); }

// Toast提示
function showToast(message, type = 'success') {
    const toast = document.createElement('div');
    toast.className = 'toast toast-' + type;
    toast.textContent = message;
    document.body.appendChild(toast);
    setTimeout(() => toast.remove(), 3000);
}

// 获取用户信息
function getUserInfo() {
    const info = localStorage.getItem('userInfo');
    return info ? JSON.parse(info) : null;
}

// 设置用户信息
function setUserInfo(info) {
    localStorage.setItem('userInfo', JSON.stringify(info));
}

// 检查登录状态
function checkLogin() {
    const token = localStorage.getItem('token');
    if (!token) {
        window.location.href = '/huafu-shop/login.html';
        return false;
    }
    return true;
}

// 登出
function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('userInfo');
    window.location.href = '/huafu-shop/login.html';
}

// 价格格式化
function formatPrice(price) {
    return '¥' + parseFloat(price).toFixed(2);
}

// 分页辅助
function renderPagination(containerId, total, current, size, callback) {
    const container = document.getElementById(containerId);
    if (!container) return;
    const totalPages = Math.ceil(total / size);
    let html = '';
    html += '<button ' + (current <= 1 ? 'disabled' : '') + ' onclick="' + callback + '(' + (current - 1) + ')">上一页</button>';
    html += '<span>第 ' + current + ' / ' + totalPages + ' 页，共 ' + total + ' 条</span>';
    html += '<button ' + (current >= totalPages ? 'disabled' : '') + ' onclick="' + callback + '(' + (current + 1) + ')">下一页</button>';
    container.innerHTML = html;
}

// 订单状态文本
function orderStatusText(status) {
    const map = { 0: '待支付', 1: '已支付', 2: '已发货', 3: '已完成', 4: '已取消', 5: '已退款' };
    return map[status] || '未知';
}

// 订单状态样式
function orderStatusClass(status) {
    const map = { 0: 'warning', 1: 'info', 2: 'info', 3: 'success', 4: 'gray', 5: 'danger' };
    return 'badge-' + (map[status] || 'gray');
}
