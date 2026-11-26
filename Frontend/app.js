/* =========================================================
   EDUSPHERE SCHOOL MANAGEMENT SYSTEM
   GLOBAL JAVASCRIPT & BACKEND INTEGRATION BRIDGE
   ========================================================= */

const API_BASE_URL = "/api";

/* =========================================================
   EDUSPHERE BACKEND API CLIENT
   ========================================================= */
const EduSphereApi = {
    isLive: false,

    async checkBackend() {
        try {
            const controller = new AbortController();
            const timeoutId = setTimeout(() => controller.abort(), 2000);
            const res = await fetch(`${API_BASE_URL}/dashboard/stats`, {
                signal: controller.signal
            });
            clearTimeout(timeoutId);
            this.isLive = res.ok;
            return res.ok;
        } catch (e) {
            this.isLive = false;
            return false;
        }
    },

    async login(username, password) {
        try {
            const res = await fetch(`${API_BASE_URL}/auth/login`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ username, password })
            });
            if (res.ok) {
                return await res.json();
            }
        } catch (e) {
            console.warn("Backend auth call failed", e);
        }
        return null;
    },

    async getStudents() {
        try {
            const res = await fetch(`${API_BASE_URL}/students`);
            if (res.ok) {
                const data = await res.json();
                EduSphereSync.suppressInterceptor = true;
                localStorage.setItem("schoolStudents", JSON.stringify(data));
                EduSphereSync.suppressInterceptor = false;
                return data;
            }
        } catch (e) {}
        return JSON.parse(localStorage.getItem("schoolStudents") || "[]");
    },

    async saveStudent(student) {
        try {
            const res = await fetch(`${API_BASE_URL}/students`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(student)
            });
            if (res.ok) return await res.json();
        } catch (e) {
            console.warn("Could not save student to backend:", e);
        }
        return null;
    },

    async getTeachers() {
        try {
            const res = await fetch(`${API_BASE_URL}/teachers`);
            if (res.ok) {
                const data = await res.json();
                EduSphereSync.suppressInterceptor = true;
                localStorage.setItem("schoolTeachers", JSON.stringify(data));
                EduSphereSync.suppressInterceptor = false;
                return data;
            }
        } catch (e) {}
        return JSON.parse(localStorage.getItem("schoolTeachers") || "[]");
    },

    async saveTeacher(teacher) {
        try {
            const res = await fetch(`${API_BASE_URL}/teachers`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(teacher)
            });
            if (res.ok) return await res.json();
        } catch (e) {
            console.warn("Could not save teacher to backend:", e);
        }
        return null;
    },

    async getClasses() {
        try {
            const res = await fetch(`${API_BASE_URL}/classes`);
            if (res.ok) {
                const data = await res.json();
                EduSphereSync.suppressInterceptor = true;
                localStorage.setItem("schoolClasses", JSON.stringify(data));
                EduSphereSync.suppressInterceptor = false;
                return data;
            }
        } catch (e) {}
        return JSON.parse(localStorage.getItem("schoolClasses") || "[]");
    },

    async saveClass(cls) {
        try {
            const res = await fetch(`${API_BASE_URL}/classes`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(cls)
            });
            if (res.ok) return await res.json();
        } catch (e) {
            console.warn("Could not save class to backend:", e);
        }
        return null;
    },

    async getSubjects() {
        try {
            const res = await fetch(`${API_BASE_URL}/subjects`);
            if (res.ok) {
                const data = await res.json();
                EduSphereSync.suppressInterceptor = true;
                localStorage.setItem("schoolSubjects", JSON.stringify(data));
                EduSphereSync.suppressInterceptor = false;
                return data;
            }
        } catch (e) {}
        return JSON.parse(localStorage.getItem("schoolSubjects") || "[]");
    },

    async saveSubject(sub) {
        try {
            const res = await fetch(`${API_BASE_URL}/subjects`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(sub)
            });
            if (res.ok) return await res.json();
        } catch (e) {
            console.warn("Could not save subject to backend:", e);
        }
        return null;
    },

    async getNotices() {
        try {
            const res = await fetch(`${API_BASE_URL}/notices`);
            if (res.ok) {
                const data = await res.json();
                EduSphereSync.suppressInterceptor = true;
                localStorage.setItem("schoolNotices", JSON.stringify(data));
                EduSphereSync.suppressInterceptor = false;
                return data;
            }
        } catch (e) {}
        return JSON.parse(localStorage.getItem("schoolNotices") || "[]");
    },

    async saveNotice(notice) {
        try {
            const res = await fetch(`${API_BASE_URL}/notices`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(notice)
            });
            if (res.ok) return await res.json();
        } catch (e) {
            console.warn("Could not save notice to backend:", e);
        }
        return null;
    },

    async getBooks() {
        try {
            const res = await fetch(`${API_BASE_URL}/library/books`);
            if (res.ok) {
                const data = await res.json();
                EduSphereSync.suppressInterceptor = true;
                localStorage.setItem("schoolBooks", JSON.stringify(data));
                EduSphereSync.suppressInterceptor = false;
                return data;
            }
        } catch (e) {}
        return JSON.parse(localStorage.getItem("schoolBooks") || "[]");
    },

    async saveBook(book) {
        try {
            const res = await fetch(`${API_BASE_URL}/library/books`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(book)
            });
            if (res.ok) return await res.json();
        } catch (e) {
            console.warn("Could not save book to backend:", e);
        }
        return null;
    },

    async getDashboardStats() {
        try {
            const res = await fetch(`${API_BASE_URL}/dashboard/stats`);
            if (res.ok) return await res.json();
        } catch (e) {}
        return null;
    }
};

/* =========================================================
   TRANSPARENT STORAGE INTERCEPTOR & SYNC
   ========================================================= */
const EduSphereSync = {
    suppressInterceptor: false,

    init() {
        const originalSetItem = localStorage.setItem.bind(localStorage);

        localStorage.setItem = function(key, value) {
            originalSetItem(key, value);

            if (EduSphereSync.suppressInterceptor) return;

            try {
                if (key === "schoolStudents") {
                    const list = JSON.parse(value);
                    if (Array.isArray(list) && list.length > 0) {
                        const latest = list[list.length - 1];
                        if (latest && !latest.syncedToBackend) {
                            EduSphereApi.saveStudent(latest);
                        }
                    }
                } else if (key === "schoolTeachers") {
                    const list = JSON.parse(value);
                    if (Array.isArray(list) && list.length > 0) {
                        const latest = list[list.length - 1];
                        if (latest && !latest.syncedToBackend) {
                            EduSphereApi.saveTeacher(latest);
                        }
                    }
                } else if (key === "schoolClasses") {
                    const list = JSON.parse(value);
                    if (Array.isArray(list) && list.length > 0) {
                        const latest = list[list.length - 1];
                        if (latest && !latest.syncedToBackend) {
                            EduSphereApi.saveClass(latest);
                        }
                    }
                } else if (key === "schoolSubjects") {
                    const list = JSON.parse(value);
                    if (Array.isArray(list) && list.length > 0) {
                        const latest = list[list.length - 1];
                        if (latest && !latest.syncedToBackend) {
                            EduSphereApi.saveSubject(latest);
                        }
                    }
                } else if (key === "schoolNotices") {
                    const list = JSON.parse(value);
                    if (Array.isArray(list) && list.length > 0) {
                        const latest = list[list.length - 1];
                        if (latest && !latest.syncedToBackend) {
                            EduSphereApi.saveNotice(latest);
                        }
                    }
                } else if (key === "schoolBooks") {
                    const list = JSON.parse(value);
                    if (Array.isArray(list) && list.length > 0) {
                        const latest = list[list.length - 1];
                        if (latest && !latest.syncedToBackend) {
                            EduSphereApi.saveBook(latest);
                        }
                    }
                }
            } catch (err) {
                // Ignore sync errors
            }
        };

        this.syncFromBackend();
        this.renderBackendBadge();
    },

    async syncFromBackend() {
        const live = await EduSphereApi.checkBackend();
        if (live) {
            console.log("%c[EduSphere] Spring Boot Backend Connected (MySQL: edusphere)", "color: #2ecc71; font-weight: bold; font-size: 12px;");
            await Promise.allSettled([
                EduSphereApi.getStudents(),
                EduSphereApi.getTeachers(),
                EduSphereApi.getClasses(),
                EduSphereApi.getSubjects(),
                EduSphereApi.getNotices(),
                EduSphereApi.getBooks()
            ]);
        } else {
            console.log("%c[EduSphere] Spring Boot Backend Offline (Running in browser storage mode)", "color: #e67e22; font-weight: bold; font-size: 12px;");
        }
        this.updateBadge(live);
    },

    renderBackendBadge() {
        if (document.getElementById("edusphere-backend-status")) return;

        const badge = document.createElement("div");
        badge.id = "edusphere-backend-status";
        badge.style.position = "fixed";
        badge.style.bottom = "12px";
        badge.style.right = "12px";
        badge.style.zIndex = "99999";
        badge.style.fontSize = "11px";
        badge.style.padding = "6px 12px";
        badge.style.borderRadius = "20px";
        badge.style.display = "flex";
        badge.style.alignItems = "center";
        badge.style.gap = "6px";
        badge.style.boxShadow = "0 2px 8px rgba(0,0,0,0.15)";
        badge.style.fontFamily = "system-ui, -apple-system, sans-serif";
        badge.style.cursor = "pointer";
        badge.title = "Click to re-check backend connection";
        badge.innerHTML = `<span style="display:inline-block;width:8px;height:8px;border-radius:50%;background:#f39c12;"></span> Checking Backend...`;

        badge.addEventListener("click", () => {
            badge.innerHTML = `<span style="display:inline-block;width:8px;height:8px;border-radius:50%;background:#f39c12;"></span> Checking...`;
            EduSphereSync.syncFromBackend();
        });

        document.body.appendChild(badge);
    },

    updateBadge(isLive) {
        const badge = document.getElementById("edusphere-backend-status");
        if (!badge) return;

        if (isLive) {
            badge.style.background = "#e8f8f5";
            badge.style.color = "#117a65";
            badge.style.border = "1px solid #a3e4d7";
            badge.innerHTML = `<span style="display:inline-block;width:8px;height:8px;border-radius:50%;background:#27ae60;"></span> Spring Boot + MySQL Live`;
        } else {
            badge.style.background = "#fef9e7";
            badge.style.color = "#b7950b";
            badge.style.border = "1px solid #f9e79f";
            badge.innerHTML = `<span style="display:inline-block;width:8px;height:8px;border-radius:50%;background:#f39c12;"></span> Local Mode (Backend Offline)`;
        }
    }
};

if (typeof document !== "undefined") {
    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", () => EduSphereSync.init());
    } else {
        EduSphereSync.init();
    }
}

/* =========================================================
   ROLE DASHBOARD ROUTES
   ========================================================= */
const ROLE_ROUTES = {
    ADMIN: "admin/dashboard.html",
    TEACHER: "teacher/dashboard.html",
    STUDENT: "student/dashboard.html",
    LIBRARIAN: "librarian/dashboard.html"
};

/* =========================================================
   BACKEND LOGIN HANDLER
   ========================================================= */
const loginForm = document.getElementById("loginForm");

if (loginForm) {
    loginForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const usernameInput = document.getElementById("username");
        const passwordInput = document.getElementById("password");
        const error = document.getElementById("loginError");

        const username = usernameInput.value.trim();
        const password = passwordInput.value;

        error.textContent = "";

        if (!username || !password) {
            error.textContent = "Please enter username and password.";
            return;
        }

        // 1. Try Backend Spring Boot + MySQL Authentication first
        let account = null;
        try {
            const apiRes = await EduSphereApi.login(username, password);
            if (apiRes && apiRes.success && apiRes.user) {
                account = {
                    username: apiRes.user.username,
                    role: apiRes.user.role,
                    name: apiRes.user.name,
                    relatedId: apiRes.user.relatedId
                };
            }
        } catch (err) {
            console.warn("Backend auth call failed", err);
        }

        if (!account) {
            error.textContent = "Invalid username or password.";
            return;
        }

        sessionStorage.setItem("schoolUser", JSON.stringify(account));

        const destination = ROLE_ROUTES[account.role];
        if (!destination) {
            sessionStorage.removeItem("schoolUser");
            error.textContent = "Your account role is not configured.";
            return;
        }

        window.location.href = destination;
    });
}

/* =========================================================
   SHOW / HIDE LOGIN PASSWORD
   ========================================================= */
const showPassword = document.getElementById("showPassword");
if (showPassword) {
    showPassword.addEventListener("click", function () {
        const passwordInput = document.getElementById("password");
        if (passwordInput.type === "password") {
            passwordInput.type = "text";
            showPassword.textContent = "Hide";
        } else {
            passwordInput.type = "password";
            showPassword.textContent = "Show";
        }
    });
}

/* =========================================================
   GET CURRENT USER
   ========================================================= */
function getCurrentUser() {
    const user = sessionStorage.getItem("schoolUser");
    if (!user) return null;
    try {
        return JSON.parse(user);
    } catch (error) {
        sessionStorage.removeItem("schoolUser");
        return null;
    }
}

/* =========================================================
   ROLE PROTECTION
   ========================================================= */
function requireRole(requiredRole) {
    const user = getCurrentUser();
    if (!user) {
        window.location.href = "../index.html";
        return null;
    }

    const actualRole = String(user.role || "").toUpperCase();
    const expectedRole = String(requiredRole || "").toUpperCase();

    if (actualRole !== expectedRole) {
        const destination = ROLE_ROUTES[actualRole];
        if (destination) {
            window.location.href = "../" + destination;
        } else {
            sessionStorage.removeItem("schoolUser");
            window.location.href = "../index.html";
        }
        return null;
    }

    return user;
}

/* =========================================================
   GLOBAL LOGOUT
   ========================================================= */
function logoutUser() {
    sessionStorage.removeItem("schoolUser");
    window.location.href = "../index.html";
}
