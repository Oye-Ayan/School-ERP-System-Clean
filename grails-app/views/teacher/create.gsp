<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Add Teacher</title>
    <meta name="layout" content="main"/>
    <style>
    .form-page { max-width:860px; }
    .form-hero { margin-bottom:24px; animation:fadeUp 0.4s ease both; }
    .form-hero h1 { font-family:'Playfair Display',serif; font-size:24px; font-weight:700; }
    .form-hero p  { font-size:13px; color:var(--muted); margin-top:4px; }
    .form-card { background:var(--white); border-radius:var(--radius); box-shadow:var(--shadow-sm); border:1px solid rgba(0,0,0,0.05); overflow:hidden; margin-bottom:20px; animation:fadeUp 0.4s ease 0.1s both; }
    .form-section-header { display:flex; align-items:center; gap:10px; padding:16px 22px; border-bottom:1px solid rgba(0,0,0,0.05); background:rgba(0,0,0,0.01); }
    .sec-icon { width:32px; height:32px; border-radius:8px; background:rgba(245,166,35,0.12); color:var(--gold); display:flex; align-items:center; justify-content:center; font-size:14px; }
    .sec-title { font-size:14px; font-weight:700; }
    .sec-sub   { font-size:12px; color:var(--muted); }
    .form-body { padding:22px; }
    .form-grid { display:grid; grid-template-columns:1fr 1fr; gap:18px; }
    .form-grid.cols-3 { grid-template-columns:1fr 1fr 1fr; }
    .form-group { display:flex; flex-direction:column; gap:6px; }
    .form-group.span-2 { grid-column:span 2; }
    label { font-size:12px; font-weight:700; color:var(--text-sub); text-transform:uppercase; letter-spacing:0.5px; }
    .form-control { padding:10px 14px; border-radius:10px; border:1px solid rgba(0,0,0,0.1); font-family:'DM Sans',sans-serif; font-size:14px; color:var(--text-main); background:var(--white); transition:var(--transition); outline:none; }
    .form-control:focus { border-color:var(--gold); box-shadow:0 0 0 3px rgba(245,166,35,0.1); }
    .form-hint { font-size:11px; color:var(--muted); }
    .required { color:var(--rose); }
    .form-actions { display:flex; align-items:center; justify-content:flex-end; gap:12px; padding-bottom:10px; }
    .btn { display:inline-flex; align-items:center; gap:8px; padding:10px 22px; border-radius:10px; font-size:13px; font-weight:600; text-decoration:none; cursor:pointer; border:none; transition:var(--transition); font-family:'DM Sans',sans-serif; }
    .btn-gold { background:var(--gold); color:var(--navy); box-shadow:0 4px 16px rgba(245,166,35,0.3); }
    .btn-gold:hover { filter:brightness(0.92); transform:translateY(-1px); }
    .btn-ghost { background:var(--white); color:var(--text-main); border:1px solid rgba(0,0,0,0.1); }
    .btn-ghost:hover { border-color:var(--gold); color:var(--gold); }

    /* NEW ERROR STYLING */
    .flash-error {
        background:#fff4f4;
        border:1px solid #f5c2c2;
        color:#842029;
        padding:16px;
        border-radius:12px;
        margin-bottom:20px;
        box-shadow:0 4px 12px rgba(0,0,0,0.05);
    }
    .flash-error ul { margin:8px 0 0 18px; }
    </style>
</head>
<body>

<div class="form-page">
    <div class="form-hero">
        <h1>Add New <span style="color:var(--gold);">Teacher</span></h1>
        <p>Fill in the details to register a new faculty member</p>
    </div>

    <g:form action="save" method="post">

        <g:hasErrors bean="${teacher}">
            <div class="flash-error">
                <strong>Please fix the following errors:</strong>
                <ul>
                    <g:eachError bean="${teacher}" var="err">
                        <li><g:message error="${err}"/></li>
                    </g:eachError>
                </ul>
            </div>
        </g:hasErrors>

        <!-- Personal Info -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-user"></i></div>
                <div>
                    <div class="sec-title">Personal Information</div>
                    <div class="sec-sub">Teacher's basic details</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid">
                    <div class="form-group">
                        <label>First Name <span class="required">*</span></label>
                        <input type="text" name="firstName" value="${params.firstName}" class="form-control" required/>
                    </div>
                    <div class="form-group">
                        <label>Last Name <span class="required">*</span></label>
                        <input type="text" name="lastName" value="${params.lastName}" class="form-control" required/>
                    </div>
                    <div class="form-group">
                        <label>Phone</label>
                        <input type="text" name="phone" value="${params.phone}" class="form-control"/>
                    </div>
                    <div class="form-group">
                        <label>Status</label>
                        <g:select name="status"
                                  from="${['ACTIVE','INACTIVE','ON_LEAVE']}"
                                  value="${params.status ?: 'ACTIVE'}"
                                  class="form-control"/>
                    </div>
                </div>
            </div>
        </div>

        <!-- Professional Info -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-graduation-cap"></i></div>
                <div>
                    <div class="sec-title">Professional Details</div>
                    <div class="sec-sub">Qualifications, designation and salary</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid cols-3">
                    <div class="form-group">
                        <label>Designation</label>
                        <input type="text" name="designation" value="${params.designation}" class="form-control"/>
                    </div>
                    <div class="form-group">
                        <label>Qualification</label>
                        <input type="text" name="qualification" value="${params.qualification}" class="form-control"/>
                    </div>
                    <div class="form-group">
                        <label>Specialization</label>
                        <input type="text" name="specialization" value="${params.specialization}" class="form-control"/>
                    </div>
                    <div class="form-group">
                        <label>Joining Date</label>
                        <input type="date" name="joiningDate"
                               value="${params.joiningDate ?: java.time.LocalDate.now()}"
                               class="form-control"/>
                    </div>
                    <div class="form-group">
                        <label>Monthly Salary (₨)</label>
                        <input type="number" name="salary" value="${params.salary}" class="form-control" min="0"/>
                    </div>
                </div>
            </div>
        </div>

        <!-- Login Account -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-lock"></i></div>
                <div>
                    <div class="sec-title">Login Account</div>
                    <div class="sec-sub">Teacher portal credentials</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid">
                    <div class="form-group">
                        <label>Username <span class="required">*</span></label>
                        <input type="text" name="username" value="${params.username}" class="form-control" required/>
                    </div>
                    <div class="form-group">
                        <label>Email <span class="required">*</span></label>
                        <input type="email" name="email" value="${params.email}" class="form-control" required/>
                    </div>
                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" class="form-control"/>
                        <span class="form-hint">Default: <code>teacher123</code></span>
                    </div>
                </div>
            </div>
        </div>

        <div class="form-actions">
            <a href="${g.createLink(action:'index')}" class="btn btn-ghost">
                <i class="fa-solid fa-arrow-left"></i> Cancel
            </a>
            <button type="submit" class="btn btn-gold">
                <i class="fa-solid fa-person-chalkboard"></i> Add Teacher
            </button>
        </div>

    </g:form>
</div>

</body>
</html>