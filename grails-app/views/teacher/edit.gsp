<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Edit — ${teacher.user?.fullName}</title>
    <meta name="layout" content="main"/>
    <style>
    .form-page { max-width:860px; }
    .form-card { background:var(--white); border-radius:var(--radius); box-shadow:var(--shadow-sm); border:1px solid rgba(0,0,0,0.05); overflow:hidden; margin-bottom:20px; animation:fadeUp 0.4s ease both; }
    .form-section-header { display:flex; align-items:center; gap:10px; padding:16px 22px; border-bottom:1px solid rgba(0,0,0,0.05); background:rgba(0,0,0,0.01); }
    .sec-icon { width:32px; height:32px; border-radius:8px; background:rgba(245,166,35,0.12); color:var(--gold); display:flex; align-items:center; justify-content:center; font-size:14px; }
    .sec-title { font-size:14px; font-weight:700; }
    .form-body { padding:22px; }
    .form-grid { display:grid; grid-template-columns:1fr 1fr; gap:18px; }
    .form-grid.cols-3 { grid-template-columns:1fr 1fr 1fr; }
    .form-group { display:flex; flex-direction:column; gap:6px; }
    label { font-size:12px; font-weight:700; color:var(--text-sub); text-transform:uppercase; letter-spacing:0.5px; }
    .form-control { padding:10px 14px; border-radius:10px; border:1px solid rgba(0,0,0,0.1); font-family:'DM Sans',sans-serif; font-size:14px; color:var(--text-main); background:var(--white); transition:var(--transition); outline:none; }
    .form-control:focus { border-color:var(--gold); box-shadow:0 0 0 3px rgba(245,166,35,0.1); }
    .form-actions { display:flex; justify-content:flex-end; gap:12px; padding-bottom:10px; }
    .btn { display:inline-flex; align-items:center; gap:8px; padding:10px 22px; border-radius:10px; font-size:13px; font-weight:600; text-decoration:none; cursor:pointer; border:none; transition:var(--transition); font-family:'DM Sans',sans-serif; }
    .btn-gold { background:var(--gold); color:var(--navy); box-shadow:0 4px 16px rgba(245,166,35,0.3); }
    .btn-gold:hover { filter:brightness(0.92); }
    .btn-ghost { background:var(--white); color:var(--text-main); border:1px solid rgba(0,0,0,0.1); }
    .btn-ghost:hover { border-color:var(--gold); color:var(--gold); }
    .edit-banner { display:flex; align-items:center; gap:12px; background:rgba(245,166,35,0.08); border:1px solid rgba(245,166,35,0.2); border-radius:10px; padding:12px 16px; margin-bottom:20px; font-size:13px; color:var(--gold); animation:fadeUp 0.3s ease both; }
    </style>
</head>
<body>

<div class="form-page">
    <div style="display:flex; align-items:center; justify-content:space-between; margin-bottom:20px; animation:fadeUp 0.3s ease both;">
        <div>
            <h1 style="font-family:'Playfair Display',serif; font-size:22px; font-weight:700;">
                Edit <span style="color:var(--gold);">Teacher</span>
            </h1>
            <p style="font-size:13px; color:var(--muted); margin-top:3px;">
                Modifying: <strong>${teacher.user?.fullName}</strong>
                <span style="font-family:'JetBrains Mono',monospace; font-size:11px;">(${teacher.teacherId})</span>
            </p>
        </div>
        <a href="${g.createLink(action:'show', id:teacher.id)}" class="btn btn-ghost">
            <i class="fa-solid fa-arrow-left"></i> Back
        </a>
    </div>

    <div class="edit-banner">
        <i class="fa-solid fa-triangle-exclamation"></i>
        Changes will update the teacher's profile and login access immediately.
    </div>

    <g:form action="update" method="post">
        <input type="hidden" name="id" value="${teacher.id}"/>

        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-user"></i></div>
                <div><div class="sec-title">Personal Information</div></div>
            </div>
            <div class="form-body">
                <div class="form-grid">
                    <div class="form-group">
                        <label>First Name</label>
                        <input type="text" name="firstName" class="form-control" value="${teacher.user?.firstName}" required/>
                    </div>
                    <div class="form-group">
                        <label>Last Name</label>
                        <input type="text" name="lastName" class="form-control" value="${teacher.user?.lastName}" required/>
                    </div>
                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email" class="form-control" value="${teacher.user?.email}" required/>
                    </div>
                    <div class="form-group">
                        <label>Phone</label>
                        <input type="text" name="phone" class="form-control" value="${teacher.user?.phone}"/>
                    </div>
                </div>
            </div>
        </div>

        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-graduation-cap"></i></div>
                <div><div class="sec-title">Professional Details</div></div>
            </div>
            <div class="form-body">
                <div class="form-grid cols-3">
                    <div class="form-group">
                        <label>Designation</label>
                        <input type="text" name="designation" class="form-control" value="${teacher.designation}"/>
                    </div>
                    <div class="form-group">
                        <label>Qualification</label>
                        <input type="text" name="qualification" class="form-control" value="${teacher.qualification}"/>
                    </div>
                    <div class="form-group">
                        <label>Specialization</label>
                        <input type="text" name="specialization" class="form-control" value="${teacher.specialization}"/>
                    </div>
                    <div class="form-group">
                        <label>Monthly Salary (₨)</label>
                        <input type="number" name="salary" class="form-control" value="${teacher.salary}" min="0"/>
                    </div>
                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" class="form-control">
                            <option value="ACTIVE"   ${teacher.status == 'ACTIVE'   ? 'selected' : ''}>Active</option>
                            <option value="INACTIVE" ${teacher.status == 'INACTIVE' ? 'selected' : ''}>Inactive</option>
                            <option value="ON_LEAVE" ${teacher.status == 'ON_LEAVE' ? 'selected' : ''}>On Leave</option>
                        </select>
                    </div>
                </div>
            </div>
        </div>

        <div class="form-actions">
            <a href="${g.createLink(action:'index')}" class="btn btn-ghost">Cancel</a>
            <button type="submit" class="btn btn-gold">
                <i class="fa-solid fa-floppy-disk"></i> Save Changes
            </button>
        </div>
    </g:form>
</div>

</body>
</html>