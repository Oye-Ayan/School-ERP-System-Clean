<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Dashboard</title>
    <meta name="layout" content="main"/>
</head>
<body>

<!-- ── STAT CARDS ── -->
<div class="stats-grid">
    <div class="stat-card emerald">
        <div class="stat-top">
            <div class="stat-icon emerald"><i class="fa-solid fa-user-graduate"></i></div>
            <span class="stat-trend up">↑ Active</span>
        </div>
        <div class="stat-value" data-count="${totalStudents}">${totalStudents}</div>
        <div class="stat-label">Total Students</div>
    </div>

    <div class="stat-card gold">
        <div class="stat-top">
            <div class="stat-icon gold"><i class="fa-solid fa-chalkboard-user"></i></div>
            <span class="stat-trend up">↑ Active</span>
        </div>
        <div class="stat-value" data-count="${totalTeachers}">${totalTeachers}</div>
        <div class="stat-label">Total Teachers</div>
    </div>

    <div class="stat-card rose">
        <div class="stat-top">
            <div class="stat-icon rose"><i class="fa-solid fa-door-open"></i></div>
            <span class="stat-trend up">This Year</span>
        </div>
        <div class="stat-value" data-count="${totalClasses}">${totalClasses}</div>
        <div class="stat-label">Active Classes</div>
    </div>

    <div class="stat-card sky">
        <div class="stat-top">
            <div class="stat-icon sky"><i class="fa-solid fa-money-bill-wave"></i></div>
            <span class="stat-trend up">Today</span>
        </div>
        <div class="stat-value">
            <g:formatNumber number="${feeCollectedToday}" type="currency" currencySymbol="₨ "/>
        </div>
        <div class="stat-label">Fee Collected Today</div>
    </div>
</div>

<!-- ── MAIN CONTENT GRID ── -->
<div class="content-grid">

    <!-- LEFT: Recent Students -->
    <div>
        <div class="card" style="margin-bottom:20px;">
            <div class="card-header">
                <div class="card-title">
                    <i class="fa-solid fa-user-graduate"></i> Recent Students
                </div>
                <a href="/student" class="card-action">View All →</a>
            </div>
            <table class="data-table">
                <thead>
                <tr>
                    <th>Student</th>
                    <th>ID</th>
                    <th>Class</th>
                    <th>Status</th>
                </tr>
                </thead>
                <tbody>
                <g:each in="${com.educore.domain.Student.list(max:6, sort:'dateCreated', order:'desc')}" var="s">
                    <tr>
                        <td>
                            <span class="avatar-sm">${s.user?.firstName?.charAt(0)}${s.user?.lastName?.charAt(0)}</span>
                            ${s.user?.fullName}
                        </td>
                        <td style="font-family:'JetBrains Mono',monospace; font-size:12px; color:var(--muted);">${s.studentId}</td>
                        <td>${s.schoolClass?.name} ${s.schoolClass?.section}</td>
                        <td>
                            <span class="badge ${s.status == 'ACTIVE' ? 'badge-success' : s.status == 'GRADUATED' ? 'badge-info' : 'badge-warning'}">
                                ${s.status}
                            </span>
                        </td>
                    </tr>
                </g:each>
                <g:if test="${!com.educore.domain.Student.count()}">
                    <tr>
                        <td colspan="4" style="text-align:center; padding:30px; color:var(--muted);">
                            <i class="fa-solid fa-inbox" style="font-size:24px; display:block; margin-bottom:8px;"></i>
                            No students yet. <a href="/student/create" style="color:var(--emerald);">Add first student →</a>
                        </td>
                    </tr>
                </g:if>
                </tbody>
            </table>
        </div>

        <!-- Mini Stats Row -->
        <div style="display:grid; grid-template-columns:1fr 1fr 1fr; gap:16px; margin-bottom:20px;">
            <div class="card" style="text-align:center; padding:20px; animation-delay:0.3s;">
                <div style="font-size:28px; font-weight:700; color:var(--emerald); font-family:'Playfair Display',serif;">
                    ${activeStudents}
                </div>
                <div style="font-size:12px; color:var(--muted); margin-top:4px;">Active Students</div>
            </div>
            <div class="card" style="text-align:center; padding:20px; animation-delay:0.35s;">
                <div style="font-size:28px; font-weight:700; color:var(--gold); font-family:'Playfair Display',serif;">
                    ${activeTeachers}
                </div>
                <div style="font-size:12px; color:var(--muted); margin-top:4px;">Active Teachers</div>
            </div>
            <div class="card" style="text-align:center; padding:20px; animation-delay:0.4s;">
                <div style="font-size:28px; font-weight:700; color:var(--sky); font-family:'Playfair Display',serif;">
                    ${totalSubjects}
                </div>
                <div style="font-size:12px; color:var(--muted); margin-top:4px;">Subjects</div>
            </div>
        </div>
    </div>

    <!-- RIGHT: Sidebar Panel -->
    <div>

        <!-- Quick Actions -->
        <div class="card" style="margin-bottom:20px;">
            <div class="card-header">
                <div class="card-title"><i class="fa-solid fa-bolt"></i> Quick Actions</div>
            </div>
            <div class="quick-actions">
                <a href="/student/create" class="quick-btn">
                    <i class="fa-solid fa-user-plus"></i>
                    Add Student
                </a>
                <a href="/teacher/create" class="quick-btn">
                    <i class="fa-solid fa-person-chalkboard"></i>
                    Add Teacher
                </a>
                <a href="/attendance" class="quick-btn">
                    <i class="fa-solid fa-clipboard-check"></i>
                    Attendance
                </a>
                <a href="/feePayment/create" class="quick-btn">
                    <i class="fa-solid fa-receipt"></i>
                    Record Fee
                </a>
            </div>
        </div>

        <!-- Announcements -->
        <div class="card" style="margin-bottom:20px;">
            <div class="card-header">
                <div class="card-title"><i class="fa-solid fa-bullhorn"></i> Announcements</div>
                <a href="/announcement/create" class="card-action">+ New</a>
            </div>
            <g:each in="${recentAnnouncements}" var="ann">
                <div class="announcement-item">
                    <div class="ann-title">${ann.title}</div>
                    <div class="ann-meta">
                        <span class="ann-priority ${ann.priority}">${ann.priority}</span>
                        <span>${ann.targetAudience}</span>
                        <span><g:formatDate date="${ann.dateCreated}" format="d MMM"/></span>
                    </div>
                </div>
            </g:each>
            <g:if test="${!recentAnnouncements}">
                <div style="text-align:center; padding:24px; color:var(--muted); font-size:13px;">
                    No active announcements
                </div>
            </g:if>
        </div>

        <!-- Fee Collection Progress -->
        <div class="card">
            <div class="card-header">
                <div class="card-title"><i class="fa-solid fa-chart-pie"></i> Fee Collection</div>
            </div>
            <div class="fee-meter">
                <div class="fee-label">
                    <span style="color:var(--muted); font-size:13px;">This Month</span>
                    <span class="amount">
                        <g:formatNumber number="${feeCollectedToday}" type="currency" currencySymbol="₨"/>
                    </span>
                </div>
                <div class="progress-track">
                    <div class="progress-fill" style="width: 62%;"></div>
                </div>
                <div style="display:flex; justify-content:space-between; margin-top:8px; font-size:11px; color:var(--muted);">
                    <span>₨ 0</span>
                    <span style="color:var(--emerald); font-weight:600;">62% collected</span>
                    <span>Target: ₨ 500,000</span>
                </div>
            </div>
            <div style="padding:0 20px 16px; display:flex; gap:10px;">
                <div style="flex:1; background:rgba(0,200,150,0.08); border-radius:8px; padding:10px; text-align:center;">
                    <div style="font-size:14px; font-weight:700; color:var(--emerald);">Paid</div>
                    <div style="font-size:11px; color:var(--muted); margin-top:2px;">
                        ${com.educore.domain.FeePayment.countByStatus('PAID')} records
                    </div>
                </div>
                <div style="flex:1; background:rgba(255,77,109,0.08); border-radius:8px; padding:10px; text-align:center;">
                    <div style="font-size:14px; font-weight:700; color:var(--rose);">Pending</div>
                    <div style="font-size:11px; color:var(--muted); margin-top:2px;">
                        ${com.educore.domain.FeePayment.countByStatus('PENDING')} records
                    </div>
                </div>
                <div style="flex:1; background:rgba(245,166,35,0.08); border-radius:8px; padding:10px; text-align:center;">
                    <div style="font-size:14px; font-weight:700; color:var(--gold);">Overdue</div>
                    <div style="font-size:11px; color:var(--muted); margin-top:2px;">
                        ${com.educore.domain.FeePayment.countByStatus('OVERDUE')} records
                    </div>
                </div>
            </div>
        </div>

    </div>
</div>

</body>
</html>