/* =========================================================
   EDUSPHERE API CLIENT & BACKEND BRIDGE
   Connects the Frontend to Spring Boot REST APIs & MySQL
   ========================================================= */

const API_BASE_URL = "/api";

const EduSphereApi = {
    // Health / Availability check
    async isBackendLive() {
        try {
            const controller = new AbortController();
            const timeoutId = setTimeout(() => controller.abort(), 2000);
            const res = await fetch(`${API_BASE_URL}/dashboard/stats`, {
                signal: controller.signal
            });
            clearTimeout(timeoutId);
            return res.ok;
        } catch (e) {
            return false;
        }
    },

    // -----------------------------------------------------
    // AUTHENTICATION
    // -----------------------------------------------------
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
            return null;
        } catch (err) {
            console.warn("Backend auth offline, using local fallback", err);
            return null;
        }
    },

    // -----------------------------------------------------
    // STUDENTS
    // -----------------------------------------------------
    async getStudents() {
        try {
            const res = await fetch(`${API_BASE_URL}/students`);
            if (res.ok) {
                const data = await res.json();
                localStorage.setItem("schoolStudents", JSON.stringify(data));
                return data;
            }
        } catch (err) {
            console.warn("Error fetching students from backend:", err);
        }
        return JSON.parse(localStorage.getItem("schoolStudents") || "[]");
    },

    async createStudent(student) {
        try {
            const res = await fetch(`${API_BASE_URL}/students`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(student)
            });
            if (res.ok) {
                const saved = await res.json();
                const existing = JSON.parse(localStorage.getItem("schoolStudents") || "[]");
                existing.push(saved);
                localStorage.setItem("schoolStudents", JSON.stringify(existing));
                return saved;
            }
        } catch (err) {
            console.error("Backend error saving student:", err);
        }
        // Fallback to local
        const existing = JSON.parse(localStorage.getItem("schoolStudents") || "[]");
        existing.push(student);
        localStorage.setItem("schoolStudents", JSON.stringify(existing));
        return student;
    },

    async updateStudent(id, student) {
        try {
            const res = await fetch(`${API_BASE_URL}/students/${id}`, {
                method: "PUT",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(student)
            });
            if (res.ok) return await res.json();
        } catch (err) {
            console.error("Backend error updating student:", err);
        }
        return null;
    },

    async deleteStudent(id) {
        try {
            await fetch(`${API_BASE_URL}/students/${id}`, { method: "DELETE" });
        } catch (err) {
            console.error("Backend error deleting student:", err);
        }
    },

    // -----------------------------------------------------
    // TEACHERS
    // -----------------------------------------------------
    async getTeachers() {
        try {
            const res = await fetch(`${API_BASE_URL}/teachers`);
            if (res.ok) {
                const data = await res.json();
                localStorage.setItem("schoolTeachers", JSON.stringify(data));
                return data;
            }
        } catch (err) {
            console.warn("Error fetching teachers:", err);
        }
        return JSON.parse(localStorage.getItem("schoolTeachers") || "[]");
    },

    async createTeacher(teacher) {
        try {
            const res = await fetch(`${API_BASE_URL}/teachers`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(teacher)
            });
            if (res.ok) {
                const saved = await res.json();
                const existing = JSON.parse(localStorage.getItem("schoolTeachers") || "[]");
                existing.push(saved);
                localStorage.setItem("schoolTeachers", JSON.stringify(existing));
                return saved;
            }
        } catch (err) {
            console.error("Error creating teacher:", err);
        }
        const existing = JSON.parse(localStorage.getItem("schoolTeachers") || "[]");
        existing.push(teacher);
        localStorage.setItem("schoolTeachers", JSON.stringify(existing));
        return teacher;
    },

    // -----------------------------------------------------
    // CLASSES
    // -----------------------------------------------------
    async getClasses() {
        try {
            const res = await fetch(`${API_BASE_URL}/classes`);
            if (res.ok) {
                const data = await res.json();
                localStorage.setItem("schoolClasses", JSON.stringify(data));
                return data;
            }
        } catch (err) {
            console.warn("Error fetching classes:", err);
        }
        return JSON.parse(localStorage.getItem("schoolClasses") || "[]");
    },

    async createClass(schoolClass) {
        try {
            const res = await fetch(`${API_BASE_URL}/classes`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(schoolClass)
            });
            if (res.ok) {
                const saved = await res.json();
                const existing = JSON.parse(localStorage.getItem("schoolClasses") || "[]");
                existing.push(saved);
                localStorage.setItem("schoolClasses", JSON.stringify(existing));
                return saved;
            }
        } catch (err) {
            console.error("Error creating class:", err);
        }
        const existing = JSON.parse(localStorage.getItem("schoolClasses") || "[]");
        existing.push(schoolClass);
        localStorage.setItem("schoolClasses", JSON.stringify(existing));
        return schoolClass;
    },

    // -----------------------------------------------------
    // SUBJECTS
    // -----------------------------------------------------
    async getSubjects() {
        try {
            const res = await fetch(`${API_BASE_URL}/subjects`);
            if (res.ok) {
                const data = await res.json();
                localStorage.setItem("schoolSubjects", JSON.stringify(data));
                return data;
            }
        } catch (err) {
            console.warn("Error fetching subjects:", err);
        }
        return JSON.parse(localStorage.getItem("schoolSubjects") || "[]");
    },

    async createSubject(subject) {
        try {
            const res = await fetch(`${API_BASE_URL}/subjects`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(subject)
            });
            if (res.ok) {
                const saved = await res.json();
                const existing = JSON.parse(localStorage.getItem("schoolSubjects") || "[]");
                existing.push(saved);
                localStorage.setItem("schoolSubjects", JSON.stringify(existing));
                return saved;
            }
        } catch (err) {
            console.error("Error creating subject:", err);
        }
        const existing = JSON.parse(localStorage.getItem("schoolSubjects") || "[]");
        existing.push(subject);
        localStorage.setItem("schoolSubjects", JSON.stringify(existing));
        return subject;
    },

    // -----------------------------------------------------
    // ATTENDANCE
    // -----------------------------------------------------
    async markAttendance(attendanceData) {
        try {
            const isArray = Array.isArray(attendanceData);
            const endpoint = isArray ? `${API_BASE_URL}/attendance/batch` : `${API_BASE_URL}/attendance`;
            const res = await fetch(endpoint, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(attendanceData)
            });
            if (res.ok) return await res.json();
        } catch (err) {
            console.error("Error marking attendance:", err);
        }
        return null;
    },

    // -----------------------------------------------------
    // NOTICES
    // -----------------------------------------------------
    async getNotices() {
        try {
            const res = await fetch(`${API_BASE_URL}/notices`);
            if (res.ok) {
                const data = await res.json();
                localStorage.setItem("schoolNotices", JSON.stringify(data));
                return data;
            }
        } catch (err) {
            console.warn("Error fetching notices:", err);
        }
        return JSON.parse(localStorage.getItem("schoolNotices") || "[]");
    },

    async createNotice(notice) {
        try {
            const res = await fetch(`${API_BASE_URL}/notices`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(notice)
            });
            if (res.ok) {
                const saved = await res.json();
                const existing = JSON.parse(localStorage.getItem("schoolNotices") || "[]");
                existing.push(saved);
                localStorage.setItem("schoolNotices", JSON.stringify(existing));
                return saved;
            }
        } catch (err) {
            console.error("Error creating notice:", err);
        }
        const existing = JSON.parse(localStorage.getItem("schoolNotices") || "[]");
        existing.push(notice);
        localStorage.setItem("schoolNotices", JSON.stringify(existing));
        return notice;
    },

    // -----------------------------------------------------
    // LIBRARY BOOKS
    // -----------------------------------------------------
    async getBooks() {
        try {
            const res = await fetch(`${API_BASE_URL}/library/books`);
            if (res.ok) {
                const data = await res.json();
                localStorage.setItem("schoolBooks", JSON.stringify(data));
                return data;
            }
        } catch (err) {
            console.warn("Error fetching books:", err);
        }
        return JSON.parse(localStorage.getItem("schoolBooks") || "[]");
    },

    async addBook(book) {
        try {
            const res = await fetch(`${API_BASE_URL}/library/books`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(book)
            });
            if (res.ok) {
                const saved = await res.json();
                const existing = JSON.parse(localStorage.getItem("schoolBooks") || "[]");
                existing.push(saved);
                localStorage.setItem("schoolBooks", JSON.stringify(existing));
                return saved;
            }
        } catch (err) {
            console.error("Error saving book:", err);
        }
        const existing = JSON.parse(localStorage.getItem("schoolBooks") || "[]");
        existing.push(book);
        localStorage.setItem("schoolBooks", JSON.stringify(existing));
        return book;
    },

    // -----------------------------------------------------
    // DASHBOARD STATS
    // -----------------------------------------------------
    async getDashboardStats() {
        try {
            const res = await fetch(`${API_BASE_URL}/dashboard/stats`);
            if (res.ok) return await res.json();
        } catch (err) {
            console.warn("Could not fetch live dashboard stats:", err);
        }
        return null;
    },

    // -----------------------------------------------------
    // AUTO SYNC ALL DATA ON PAGE LOAD
    // -----------------------------------------------------
    async syncAll() {
        const live = await this.isBackendLive();
        if (!live) {
            console.info("%c[EduSphere] Spring Boot Backend is currently offline. Running in local browser storage mode.", "color: #e67e22; font-weight: bold;");
            return false;
        }

        console.info("%c[EduSphere] Connected to Spring Boot Backend + MySQL! Syncing data...", "color: #27ae60; font-weight: bold;");

        try {
            await Promise.allSettled([
                this.getStudents(),
                this.getTeachers(),
                this.getClasses(),
                this.getSubjects(),
                this.getNotices(),
                this.getBooks()
            ]);
            return true;
        } catch (e) {
            console.warn("[EduSphere] Sync completed with partial items", e);
            return true;
        }
    }
};

// Auto-run synchronization when any page loads
document.addEventListener("DOMContentLoaded", () => {
    EduSphereApi.syncAll();
});
