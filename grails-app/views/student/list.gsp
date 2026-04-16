<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Students</title>
    <meta name="layout" content="main"/>
    <style>
    .page-hero {
        display: flex; align-items: center; justify-content: space-between;
        margin-bottom: 24px; animation: fadeUp 0.4s ease both;
    }
    .page-hero-left h1 {
        font-family: 'Playfair Display', serif;
        font-size: 26px; font-weight: 700; color: var(--text-main);
    }
    .page-hero-left p { font-size: 13px; color: var(--muted); margin-top: 3px; }

    .btn {
        display: inline-flex; align-items: center; gap: 8px;
        padding: 10px 20px; border-radius: 10px; font-size: 13px;
        font-weight: 600; text-decoration: none; cursor: pointer;
        border: none; transition: var(--transition); font-family: 'DM Sans', sans-serif;
    }
    .btn-primary {
        background: var(--emerald); color: var(--navy);
        box-shadow: 0 4px 16px rgba(0,200,150,0.3);
    }
    .btn-primary:hover { background: var(--emerald-dk); transform: translateY(-1px); }
    .btn-ghost {
        background: var(--white); color: var(--text-main);
        border: 1px solid rgba(0,0,0,0.1);
    }
    .btn-ghost:hover { border-color: var(--emerald); color: var(--emerald); }
    .btn-danger {
        background: rgba(255,77,109,0.1); color: var(--rose);
        border: 1px solid rgba(255,77,109,0.2);
    }
    .btn-danger:hover { background: var(--rose); color: white; }

    .filter-bar {
        display: flex; gap: 12px; margin-bottom: 20px;
        animation: fadeUp 0.4s ease 0.1s both;
    }
    .filter-search {
        flex: 1; display: flex; align-items: center; gap: 8px;
        background: var(--white); border: 1px solid rgba(0,0,0,0.08);
        border-radius: 10px; padding: 10px 16px;
        box-shadow: var(--shadow-sm);
    }
    .filter-search:focus-within {
        border-color: var(--emerald);
        box-shadow: 0 0 0 3px rgba(0,200,150,0.1);
    }
    .filter-search input {
        border: none; outline: none; background: transparent;
        font-size: 13px; font-family: 'DM Sans', sans-serif;
        color: var(--text-main); width: 100%;
    }
    .filter-search i { color: var(--muted); }

    .stat-pills { display: flex; gap: 10px; }
    .stat-pill {
        display: flex; align-items: center; gap: 8px;
        background: var(--white); border: 1px solid rgba(0,0,0,0.08);
        border-radius: 10px; padding: 9px 16px; font-size: 13px;
        box-shadow: var(--shadow-sm); white-space: nowrap;
    }
    .pill-dot { width: 8px; height: 8px; border-radius: 50%; }

    .students-table-wrap {
        background: var(--white); border-radius: var(--radius);
        box-shadow: var(--shadow-sm); border: 1px solid rgba(0,0,0,0.05);
        overflow: hidden; animation: fadeUp 0.4s ease 0.2s both;
    }
    .table-header {
        display: flex; align-items: center; justify-content: space-between;
        padding: 16px 20px; border-bottom: 1px solid rgba(0,0,0,0.05);
    }
    .table-title { font-size: 15px; font-weight: 700; color: var(--text-main); }
    .table-count {
        font-size: 12px; color: var(--muted);
        background: var(--off-white); padding: 3px 10px;
        border-radius: 20px; margin-left: 8px;
    }

    .student-row td { padding: 14px 16px; }
    .student-name { font-weight: 600; font-size: 14px; }
    .student-email { font-size: 12px; color: var(--muted); margin-top: 2px; }
    .student-id-code {
        font-family: 'JetBrains Mono', monospace;
        font-size: 12px; color: var(--muted);
        background: var(--off-white); padding: 2px 8px;
        border-radius: 6px;
    }

    .action-btns { display: flex; gap: 6px; }
    .action-btn {
        width: 30px; height: 30px; border-radius: 8px;
        display: flex; align-items: center; justify-content: center;
        font-size: 12px; text-decoration: none;
        transition: var(--transition); border: none; cursor: pointer;
    }
    .action-btn.view   { background: rgba(56,189,248,0.1); color: var(--sky); }
    .action-btn.edit   { background: rgba(245,166,35,0.1); color: var(--gold); }
    .action-btn.delete { background: rgba(255,77,109,0.1); color: var(--rose); }
    .action-btn:hover  { transform: scale(1.1); }

    .flash-msg {
        display: flex; align-items: center; gap: 10px;
        padding: 12px 18px; border-radius: 10px; margin-bottom: 20px;
        font-size: 13px; font-weight: 500;
        animation: fadeUp 0.3s ease both;
    }
    .flash-success { background: rgba(0,200,150,0.1); color: var(--emerald); border: 1px solid rgba(0,200,150,0.2); }
    .flash-error   { background: rgba(255,77,109,0.1); color: var(--rose);    border: 1px solid rgba(255,77,109,0.2); }

    .empty-state {
        text-align: center; padding: 60px 20px; color: var(--muted);
    }
    .empty-state i { font-size: 48px; margin-bottom: 16px; display: block; opacity: 0.4; }
    .empty-state h3 { font-size: 16px; font-weight: 600; color: var(--text-sub); margin-bottom: 8px; }
    .empty-state p  { font-size: 13px; }
    </style>
</head>
<body>

<g:if test="${flash.success}">
    <div class="flash-msg flash-success"><i class="fa-solid fa-circle-check"></i> ${flash.success}</div>
</g:if>
<g:if test="${flash.error}">
    <div class="flash-msg flash-error"><i class="fa-solid fa-circle-exclamation"></i> ${flash.error}</div>
</g:if>

<!-- Page Hero -->
<div class="page-hero">
    <div class="page-hero-left">
        <h1>Students <span style="color:var(--emerald);">Directory</span></h1>
        <p>Manage all enrolled students, profiles and academic records</p>
    </div>
    <a href="${g.createLink(action:'create')}" class="btn btn-primary">
        <i class="fa-solid fa-user-plus"></i> Add New Student
    </a>
</div>

<!-- Filter Bar -->
<div class="filter-bar">
    <form action="${g.createLink(action:'list')}" method="get" style="flex:1; display:flex; gap:12px;">
        <div class="filter-search" style="flex:1;">
            <i class="fa-solid fa-magnifying-glass"></i>
            <input type="text" name="q" value="${query}" placeholder="Search by name, student ID..."/>
        </div>
        <button type="submit" class="btn btn-ghost"><i class="fa-solid fa-filter"></i> Filter</button>
        <g:if test="${query}">
            <a href="${g.createLink(action:'list')}" class="btn btn-ghost">
                <i class="fa-solid fa-xmark"></i> Clear
            </a>
        </g:if>
    </form>

    <div class="stat-pills">
        <div class="stat-pill">
            <span class="pill-dot" style="background:var(--emerald);"></span>
            <strong>${totalCount}</strong> Total
        </div>
        <div class="stat-pill">
            <span class="pill-dot" style="background:var(--sky);"></span>
            <strong>${activeCount}</strong> Active
        </div>
    </div>
</div>

<!-- Table -->
<div class="students-table-wrap">
    <div class="table-header">
        <div>
            <span class="table-title">All Students</span>
            <span class="table-count">${students.size()} shown</span>
        </div>
        <div style="display:flex; gap:8px;">
            <button class="btn btn-ghost" style="font-size:12px; padding:6px 12px;">
                <i class="fa-solid fa-download"></i> Export
            </button>
        </div>
    </div>

    <g:if test="${students}">
        <table class="data-table">
            <thead>
            <tr>
                <th>#</th>
                <th>Student</th>
                <th>Student ID</th>
                <th>Class</th>
                <th>Gender</th>
                <th>Guardian</th>
                <th>Status</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <g:each in="${students}" var="s" status="i">
                <tr class="student-row">
                    <td style="color:var(--muted); font-size:12px; width:40px;">${i + 1}</td>
                    <td>
                        <div style="display:flex; align-items:center; gap:10px;">
                            <div class="avatar-sm" style="width:38px;height:38px;font-size:13px;flex-shrink:0;">
                                ${s.user?.firstName?.charAt(0)}${s.user?.lastName?.charAt(0)}
                            </div>
                            <div>
                                <div class="student-name">${s.user?.fullName}</div>
                                <div class="student-email">${s.user?.email}</div>
                            </div>
                        </div>
                    </td>
                    <td><span class="student-id-code">${s.studentId}</span></td>
                    <td>
                        <g:if test="${s.schoolClass}">
                            <span style="font-weight:600;">${s.schoolClass.name}</span>
                            <span style="color:var(--muted);"> ${s.schoolClass.section}</span>
                        </g:if>
                        <g:else><span style="color:var(--muted);">—</span></g:else>
                    </td>
                    <td style="font-size:13px;">
                        <g:if test="${s.gender == 'FEMALE'}">
                            <span style="color:#f472b6;">♀ Female</span>
                        </g:if>
                        <g:elseif test="${s.gender == 'MALE'}">
                            <span style="color:var(--sky);">♂ Male</span>
                        </g:elseif>
                        <g:else><span style="color:var(--muted);">—</span></g:else>
                    </td>
                    <td style="font-size:13px;">
                        ${s.guardian?.fullName ?: '—'}
                    </td>
                    <td>
                        <span class="badge ${s.status == 'ACTIVE' ? 'badge-success' : s.status == 'GRADUATED' ? 'badge-info' : s.status == 'SUSPENDED' ? 'badge-danger' : 'badge-warning'}">
                            ${s.status}
                        </span>
                    </td>
                    <td>
                        <div class="action-btns">
                            <a href="${g.createLink(action:'show', id:s.id)}" class="action-btn view" title="View Profile">
                                <i class="fa-solid fa-eye"></i>
                            </a>
                            <a href="${g.createLink(action:'edit', id:s.id)}" class="action-btn edit" title="Edit">
                                <i class="fa-solid fa-pen"></i>
                            </a>
                            <g:form action="delete" method="post" style="display:inline;">
                                <input type="hidden" name="id" value="${s.id}"/>
                                <button type="submit" class="action-btn delete" title="Delete"
                                        onclick="return confirm('Remove ${s.user?.fullName}? This cannot be undone.')">
                                    <i class="fa-solid fa-trash"></i>
                                </button>
                            </g:form>
                        </div>
                    </td>
                </tr>
            </g:each>
            </tbody>
        </table>
    </g:if>
    <g:else>
        <div class="empty-state">
            <i class="fa-solid fa-user-graduate"></i>
            <h3>No students found</h3>
            <p>
                <g:if test="${query}">No results for "<strong>${query}</strong>". Try a different search.</g:if>
                <g:else>Get started by <a href="${g.createLink(action:'create')}" style="color:var(--emerald);">adding your first student →</a></g:else>
            </p>
        </div>
    </g:else>
</div>

</body>
</html>