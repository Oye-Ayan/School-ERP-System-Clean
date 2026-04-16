<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Teachers</title>
    <meta name="layout" content="main"/>
    <style>
    .page-hero { display:flex; align-items:center; justify-content:space-between; margin-bottom:24px; animation:fadeUp 0.4s ease both; }
    .page-hero-left h1 { font-family:'Playfair Display',serif; font-size:26px; font-weight:700; }
    .page-hero-left p  { font-size:13px; color:var(--muted); margin-top:3px; }

    .btn { display:inline-flex; align-items:center; gap:8px; padding:10px 20px; border-radius:10px; font-size:13px; font-weight:600; text-decoration:none; cursor:pointer; border:none; transition:var(--transition); font-family:'DM Sans',sans-serif; }
    .btn-primary { background:var(--emerald); color:var(--navy); box-shadow:0 4px 16px rgba(0,200,150,0.3); }
    .btn-primary:hover { background:var(--emerald-dk); transform:translateY(-1px); }
    .btn-ghost { background:var(--white); color:var(--text-main); border:1px solid rgba(0,0,0,0.1); }
    .btn-ghost:hover { border-color:var(--emerald); color:var(--emerald); }

    .filter-bar { display:flex; gap:12px; margin-bottom:20px; animation:fadeUp 0.4s ease 0.1s both; }
    .filter-search { flex:1; display:flex; align-items:center; gap:8px; background:var(--white); border:1px solid rgba(0,0,0,0.08); border-radius:10px; padding:10px 16px; box-shadow:var(--shadow-sm); }
    .filter-search:focus-within { border-color:var(--emerald); box-shadow:0 0 0 3px rgba(0,200,150,0.1); }
    .filter-search input { border:none; outline:none; background:transparent; font-size:13px; font-family:'DM Sans',sans-serif; color:var(--text-main); width:100%; }
    .stat-pills { display:flex; gap:10px; }
    .stat-pill { display:flex; align-items:center; gap:8px; background:var(--white); border:1px solid rgba(0,0,0,0.08); border-radius:10px; padding:9px 16px; font-size:13px; box-shadow:var(--shadow-sm); white-space:nowrap; }
    .pill-dot { width:8px; height:8px; border-radius:50%; }

    .teachers-table-wrap { background:var(--white); border-radius:var(--radius); box-shadow:var(--shadow-sm); border:1px solid rgba(0,0,0,0.05); overflow:hidden; animation:fadeUp 0.4s ease 0.2s both; }
    .table-header { display:flex; align-items:center; justify-content:space-between; padding:16px 20px; border-bottom:1px solid rgba(0,0,0,0.05); }
    .table-title { font-size:15px; font-weight:700; color:var(--text-main); }
    .table-count { font-size:12px; color:var(--muted); background:var(--off-white); padding:3px 10px; border-radius:20px; margin-left:8px; }

    .teacher-row td { padding:14px 16px; }
    .teacher-name { font-weight:600; font-size:14px; }
    .teacher-email { font-size:12px; color:var(--muted); margin-top:2px; }
    .teacher-id-code { font-family:'JetBrains Mono',monospace; font-size:12px; color:var(--muted); background:var(--off-white); padding:2px 8px; border-radius:6px; }

    .action-btns { display:flex; gap:6px; }
    .action-btn { width:30px; height:30px; border-radius:8px; display:flex; align-items:center; justify-content:center; font-size:12px; text-decoration:none; transition:var(--transition); border:none; cursor:pointer; }
    .action-btn.view   { background:rgba(56,189,248,0.1); color:var(--sky); }
    .action-btn.edit   { background:rgba(245,166,35,0.1); color:var(--gold); }
    .action-btn.delete { background:rgba(255,77,109,0.1); color:var(--rose); }
    .action-btn:hover  { transform:scale(1.1); }

    .flash-msg { display:flex; align-items:center; gap:10px; padding:12px 18px; border-radius:10px; margin-bottom:20px; font-size:13px; font-weight:500; animation:fadeUp 0.3s ease both; }
    .flash-success { background:rgba(0,200,150,0.1); color:var(--emerald); border:1px solid rgba(0,200,150,0.2); }
    .flash-error   { background:rgba(255,77,109,0.1); color:var(--rose);    border:1px solid rgba(255,77,109,0.2); }

    .empty-state { text-align:center; padding:60px 20px; color:var(--muted); }
    .empty-state i { font-size:48px; margin-bottom:16px; display:block; opacity:0.4; }
    .empty-state h3 { font-size:16px; font-weight:600; color:var(--text-sub); margin-bottom:8px; }
    .empty-state p  { font-size:13px; }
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
        <h1>Teachers <span style="color:var(--gold);">Faculty</span></h1>
        <p>Manage teaching staff, qualifications and assignments</p>
    </div>
    <a href="${g.createLink(action:'create')}" class="btn btn-primary">
        <i class="fa-solid fa-person-chalkboard"></i> Add New Teacher
    </a>
</div>

<!-- Filter Bar -->
<div class="filter-bar">
    <form action="${g.createLink(action:'index')}" method="get" style="flex:1; display:flex; gap:12px;">
        <div class="filter-search" style="flex:1;">
            <i class="fa-solid fa-magnifying-glass"></i>
            <input type="text" name="q" value="${query}" placeholder="Search by name, teacher ID..."/>
        </div>
        <button type="submit" class="btn btn-ghost"><i class="fa-solid fa-filter"></i> Filter</button>
        <g:if test="${query}">
            <a href="${g.createLink(action:'index')}" class="btn btn-ghost"><i class="fa-solid fa-xmark"></i> Clear</a>
        </g:if>
    </form>

    <div class="stat-pills">
        <div class="stat-pill">
            <span class="pill-dot" style="background:var(--gold);"></span>
            <strong>${totalCount}</strong> Total
        </div>
        <div class="stat-pill">
            <span class="pill-dot" style="background:var(--emerald);"></span>
            <strong>${activeCount}</strong> Active
        </div>
    </div>
</div>

<!-- Table -->
<div class="teachers-table-wrap">
    <div class="table-header">
        <div>
            <span class="table-title">All Teachers</span>
            <span class="table-count">${teachers.size()} shown</span>
        </div>
        <div style="display:flex; gap:8px;">
            <button class="btn btn-ghost" style="font-size:12px; padding:6px 12px;">
                <i class="fa-solid fa-download"></i> Export
            </button>
        </div>
    </div>

    <g:if test="${teachers}">
        <table class="data-table">
            <thead>
            <tr>
                <th>#</th>
                <th>Teacher</th>
                <th>Teacher ID</th>
                <th>Designation</th>
                <th>Specialization</th>
                <th>Salary</th>
                <th>Status</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <g:each in="${teachers}" var="t" status="i">
                <tr class="teacher-row">
                    <td style="color:var(--muted); font-size:12px; width:40px;">${i + 1}</td>
                    <td>
                        <div style="display:flex; align-items:center; gap:10px;">
                            <div class="avatar-sm" style="width:38px;height:38px;font-size:13px;flex-shrink:0;background:linear-gradient(135deg,var(--gold),#f97316);">
                                ${t.user?.firstName?.charAt(0)}${t.user?.lastName?.charAt(0)}
                            </div>
                            <div>
                                <div class="teacher-name">${t.user?.fullName}</div>
                                <div class="teacher-email">${t.user?.email}</div>
                            </div>
                        </div>
                    </td>
                    <td><span class="teacher-id-code">${t.teacherId}</span></td>
                    <td style="font-size:13px;">${t.designation ?: '—'}</td>
                    <td style="font-size:13px;">${t.specialization ?: '—'}</td>
                    <td style="font-family:'JetBrains Mono',monospace;font-size:13px;color:var(--emerald);">
                        <g:if test="${t.salary}">₨${String.format('%,.0f', t.salary)}</g:if>
                        <g:else>—</g:else>
                    </td>
                    <td>
                        <span class="badge ${t.status == 'ACTIVE' ? 'badge-success' : t.status == 'ON_LEAVE' ? 'badge-warning' : 'badge-danger'}">
                            ${t.status}
                        </span>
                    </td>
                    <td>
                        <div class="action-btns">
                            <a href="${g.createLink(action:'show', id:t.id)}" class="action-btn view" title="View Profile">
                                <i class="fa-solid fa-eye"></i>
                            </a>
                            <a href="${g.createLink(action:'edit', id:t.id)}" class="action-btn edit" title="Edit">
                                <i class="fa-solid fa-pen"></i>
                            </a>
                            <g:form action="delete" method="post" style="display:inline;">
                                <input type="hidden" name="id" value="${t.id}"/>
                                <button type="submit" class="action-btn delete" title="Delete"
                                        onclick="return confirm('Remove ${t.user?.fullName}? This cannot be undone.')">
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
            <i class="fa-solid fa-chalkboard-user"></i>
            <h3>No teachers found</h3>
            <p>
                <g:if test="${query}">No results for "<strong>${query}</strong>". Try a different search.</g:if>
                <g:else>Get started by <a href="${g.createLink(action:'create')}" style="color:var(--emerald);">adding your first teacher →</a></g:else>
            </p>
        </div>
    </g:else>
</div>

</body>
</html>