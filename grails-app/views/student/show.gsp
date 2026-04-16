<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>${student.user?.fullName} — Profile</title>
    <meta name="layout" content="main"/>
    <style>
    .profile-layout { display: grid; grid-template-columns: 300px 1fr; gap: 20px; }


    .profile-card {
        background: var(--white); border-radius: var(--radius);
        box-shadow: var(--shadow-sm); border: 1px solid rgba(0,0,0,0.05);
        overflow: hidden; animation: fadeUp 0.4s ease both;
    }
    .profile-cover {
        height: 100px;
        background: linear-gradient(135deg, var(--navy) 0%, var(--navy-mid) 50%, rgba(0,200,150,0.3) 100%);
        position: relative;
    }
    .profile-avatar-wrap {
        display: flex; justify-content: center;
        margin-top: -36px; position: relative;
    }
    .profile-avatar {
        width: 72px; height: 72px; border-radius: 50%;
        background: linear-gradient(135deg, var(--emerald), var(--sky));
        display: flex; align-items: center; justify-content: center;
        font-size: 26px; font-weight: 800; color: var(--navy);
        border: 4px solid var(--white);
        box-shadow: 0 4px 16px rgba(0,0,0,0.15);
    }
    .profile-body { padding: 12px 20px 20px; text-align: center; }
    .profile-name {
        font-family: 'Playfair Display', serif;
        font-size: 19px; font-weight: 700; margin-bottom: 4px;
    }
    .profile-id {
        font-family: 'JetBrains Mono', monospace;
        font-size: 12px; color: var(--muted);
        background: var(--off-white); padding: 3px 10px;
        border-radius: 20px; display: inline-block; margin-bottom: 10px;
    }

    .profile-details { text-align: left; margin-top: 16px; }
    .detail-row {
        display: flex; justify-content: space-between; align-items: center;
        padding: 9px 0; border-bottom: 1px solid rgba(0,0,0,0.04);
        font-size: 13px;
    }
    .detail-row:last-child { border-bottom: none; }
    .detail-key { color: var(--muted); font-weight: 500; }
    .detail-val { font-weight: 600; color: var(--text-main); text-align: right; max-width: 55%; }

    .info-card {
        background: var(--white); border-radius: var(--radius);
        box-shadow: var(--shadow-sm); border: 1px solid rgba(0,0,0,0.05);
        overflow: hidden; margin-bottom: 16px;
        animation: fadeUp 0.4s ease 0.15s both;
    }
    .info-card-header {
        padding: 14px 20px; border-bottom: 1px solid rgba(0,0,0,0.05);
        display: flex; align-items: center; justify-content: space-between;
    }
    .info-card-title {
        font-size: 14px; font-weight: 700;
        display: flex; align-items: center; gap: 8px;
    }
    .info-card-title i { color: var(--emerald); }

    .btn { display:inline-flex; align-items:center; gap:8px; padding:8px 16px; border-radius:9px; font-size:12px; font-weight:600; text-decoration:none; cursor:pointer; border:none; transition:var(--transition); font-family:'DM Sans',sans-serif; }
    .btn-primary { background:var(--emerald); color:var(--navy); }
    .btn-ghost { background:var(--white); color:var(--text-main); border:1px solid rgba(0,0,0,0.1); }
    .btn-ghost:hover { border-color:var(--emerald); color:var(--emerald); }
    .btn-warning { background:rgba(245,166,35,0.1); color:var(--gold); border:1px solid rgba(245,166,35,0.2); }
    </style>
</head>
<body>

<!-- Breadcrumb -->
<div style="display:flex; align-items:center; gap:8px; margin-bottom:20px; font-size:13px; animation: fadeUp 0.3s ease both;">
    <a href="${g.createLink(controller:'student', action:'list')}" style="color:var(--muted); text-decoration:none;">Students</a>
    <i class="fa-solid fa-chevron-right" style="font-size:10px; color:var(--muted);"></i>
    <span style="font-weight:600;">${student.user?.fullName}</span>
</div>

<div style="display:flex; align-items:center; justify-content:space-between; margin-bottom:20px; animation:fadeUp 0.3s ease both;">
    <div>
        <h1 style="font-family:'Playfair Display',serif; font-size:22px; font-weight:700;">
            Student <span style="color:var(--emerald);">Profile</span>
        </h1>
    </div>
    <div style="display:flex; gap:8px;">
        <a href="${g.createLink(action:'list')}" class="btn btn-ghost">
            <i class="fa-solid fa-arrow-left"></i> Back
        </a>
        <a href="${g.createLink(action:'edit', id:student.id)}" class="btn btn-warning">
            <i class="fa-solid fa-pen"></i> Edit
        </a>
    </div>
</div>

<div class="profile-layout">

    <!-- Left: Profile Card -->
    <div>
        <div class="profile-card">
            <div class="profile-cover"></div>
            <div class="profile-avatar-wrap">
                <div class="profile-avatar">
                    ${student.user?.firstName?.charAt(0)}${student.user?.lastName?.charAt(0)}
                </div>
            </div>
            <div class="profile-body">
                <div class="profile-name">${student.user?.fullName}</div>
                <span class="profile-id">${student.studentId}</span>
                <span class="badge ${student.status == 'ACTIVE' ? 'badge-success' : 'badge-warning'}">${student.status}</span>

                <div class="profile-details">
                    <div class="detail-row">
                        <span class="detail-key">Username</span>
                        <span class="detail-val" style="font-family:'JetBrains Mono',monospace; font-size:12px;">@${student.user?.username}</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Email</span>
                        <span class="detail-val" style="font-size:12px;">${student.user?.email}</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Phone</span>
                        <span class="detail-val">${student.user?.phone ?: '—'}</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Gender</span>
                        <span class="detail-val">${student.gender ?: '—'}</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Blood Group</span>
                        <span class="detail-val">${student.bloodGroup ?: '—'}</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Date of Birth</span>
                        <span class="detail-val">
                            <g:if test="${student.dateOfBirth}">
                                <g:formatDate date="${student.dateOfBirth}" format="dd MMM yyyy"/>
                            </g:if>
                            <g:else>—</g:else>
                        </span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Admitted</span>
                        <span class="detail-val">${student.admissionDate ?: '—'}</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Class</span>
                        <span class="detail-val">
                            <g:if test="${student.schoolClass}">
                                ${student.schoolClass.name} ${student.schoolClass.section}
                            </g:if>
                            <g:else>Not Assigned</g:else>
                        </span>
                    </div>
                    <g:if test="${student.address}">
                        <div class="detail-row">
                            <span class="detail-key">Address</span>
                            <span class="detail-val" style="font-size:12px;">${student.address}</span>
                        </div>
                    </g:if>
                </div>
            </div>
        </div>

    <!-- Guardian Card -->
        <g:if test="${student.guardian}">
            <div class="info-card" style="margin-top:16px;">
                <div class="info-card-header">
                    <div class="info-card-title">
                        <i class="fa-solid fa-people-roof"></i> Guardian
                    </div>
                </div>
                <div style="padding:16px 20px;">
                    <div class="detail-row">
                        <span class="detail-key">Name</span>
                        <span class="detail-val">${student.guardian.fullName}</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Relation</span>
                        <span class="detail-val">${student.guardian.relationship}</span>
                    </div>
                    <div class="detail-row">
                        <span class="detail-key">Phone</span>
                        <span class="detail-val">${student.guardian.phone}</span>
                    </div>
                    <g:if test="${student.guardian.email}">
                        <div class="detail-row">
                            <span class="detail-key">Email</span>
                            <span class="detail-val" style="font-size:12px;">${student.guardian.email}</span>
                        </div>
                    </g:if>
                </div>
            </div>
        </g:if>
    </div>

    <!-- Right: Grades & Attendance -->
    <div>
        <!-- Recent Grades -->
        <div class="info-card">
            <div class="info-card-header">
                <div class="info-card-title">
                    <i class="fa-solid fa-star-half-stroke"></i> Recent Grades
                </div>
                <a href="/grade" class="btn btn-ghost" style="font-size:11px; padding:5px 10px;">View All</a>
            </div>
            <g:if test="${grades}">
                <table class="data-table">
                    <thead><tr>
                        <th>Subject</th><th>Exam</th><th>Marks</th><th>Grade</th><th>Date</th>
                    </tr></thead>
                    <tbody>
                    <g:each in="${grades}" var="g">
                        <tr>
                            <td style="font-weight:600;">${g.subject?.name}</td>
                            <td><span class="badge badge-info">${g.examType}</span></td>
                            <td style="font-family:'JetBrains Mono',monospace; font-size:13px;">
                                ${g.marksObtained} / ${g.totalMarks}
                            </td>
                            <td>
                                <span class="badge ${g.grade in ['A+','A'] ? 'badge-success' : g.grade in ['B+','B'] ? 'badge-info' : g.grade == 'F' ? 'badge-danger' : 'badge-warning'}">
                                    ${g.grade ?: '—'}
                                </span>
                            </td>
                            <td style="font-size:12px; color:var(--muted);">
                                <g:if test="${g.examDate}"><g:formatDate date="${g.examDate}" format="dd MMM"/></g:if>
                                <g:else>—</g:else>
                            </td>
                        </tr>
                    </g:each>
                    </tbody>
                </table>
            </g:if>
            <g:else>
                <div style="text-align:center; padding:30px; color:var(--muted); font-size:13px;">
                    <i class="fa-solid fa-star" style="display:block; font-size:24px; margin-bottom:8px; opacity:0.3;"></i>
                    No grades recorded yet
                </div>
            </g:else>
        </div>

        <!-- Attendance Summary -->
        <div class="info-card">
            <div class="info-card-header">
                <div class="info-card-title">
                    <i class="fa-solid fa-clipboard-check"></i> Attendance
                </div>
            </div>
            <g:if test="${attendance}">
                <table class="data-table">
                    <thead><tr>
                        <th>Date</th><th>Subject</th><th>Status</th>
                    </tr></thead>
                    <tbody>
                    <g:each in="${attendance}" var="a">
                        <tr>
                            <td style="font-size:13px;">
                                <g:formatDate date="${a.attendanceDate}" format="dd MMM yyyy"/>
                            </td>
                            <td>${a.subject?.name ?: '—'}</td>
                            <td>
                                <span class="badge ${a.status == 'PRESENT' ? 'badge-success' : a.status == 'LATE' ? 'badge-warning' : a.status == 'EXCUSED' ? 'badge-info' : 'badge-danger'}">
                                    ${a.status}
                                </span>
                            </td>
                        </tr>
                    </g:each>
                    </tbody>
                </table>
            </g:if>
            <g:else>
                <div style="text-align:center; padding:30px; color:var(--muted); font-size:13px;">
                    <i class="fa-solid fa-calendar-check" style="display:block; font-size:24px; margin-bottom:8px; opacity:0.3;"></i>
                    No attendance records yet
                </div>
            </g:else>
        </div>
    </div>

</div>

</body>
</html>