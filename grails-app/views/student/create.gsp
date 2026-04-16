<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Add Student</title>
    <meta name="layout" content="main"/>
    <style>
    .form-page { max-width: 860px; }
    .form-hero { margin-bottom: 24px; animation: fadeUp 0.4s ease both; }
    .form-hero h1 {
        font-family: 'Playfair Display', serif;
        font-size: 24px; font-weight: 700;
    }
    .form-hero p { font-size: 13px; color: var(--muted); margin-top: 4px; }

    .form-card {
        background: var(--white); border-radius: var(--radius);
        box-shadow: var(--shadow-sm); border: 1px solid rgba(0,0,0,0.05);
        overflow: hidden; margin-bottom: 20px;
        animation: fadeUp 0.4s ease 0.1s both;
    }
    .form-section-header {
        display: flex; align-items: center; gap: 10px;
        padding: 16px 22px; border-bottom: 1px solid rgba(0,0,0,0.05);
        background: rgba(0,0,0,0.01);
    }
    .form-section-header .sec-icon {
        width: 32px; height: 32px; border-radius: 8px;
        background: var(--emerald-gl); color: var(--emerald);
        display: flex; align-items: center; justify-content: center; font-size: 14px;
    }
    .form-section-header .sec-title { font-size: 14px; font-weight: 700; }
    .form-section-header .sec-sub   { font-size: 12px; color: var(--muted); }

    .form-body { padding: 22px; }
    .form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 18px; }
    .form-grid.cols-3 { grid-template-columns: 1fr 1fr 1fr; }
    .form-group { display: flex; flex-direction: column; gap: 6px; }
    .form-group.span-2 { grid-column: span 2; }

    label {
        font-size: 12px; font-weight: 700; color: var(--text-sub);
        text-transform: uppercase; letter-spacing: 0.5px;
    }
    .form-control {
        padding: 10px 14px; border-radius: 10px;
        border: 1px solid rgba(0,0,0,0.1);
        font-family: 'DM Sans', sans-serif; font-size: 14px;
        color: var(--text-main); background: var(--white);
        transition: var(--transition); outline: none;
    }
    .form-control:focus {
        border-color: var(--emerald);
        box-shadow: 0 0 0 3px rgba(0,200,150,0.1);
    }
    select.form-control { cursor: pointer; }
    textarea.form-control { resize: vertical; min-height: 80px; }

    .form-hint { font-size: 11px; color: var(--muted); margin-top: 2px; }
    .required { color: var(--rose); }

    .form-actions {
        display: flex; align-items: center; justify-content: flex-end;
        gap: 12px; padding: 20px 22px;
        border-top: 1px solid rgba(0,0,0,0.05);
        background: rgba(0,0,0,0.01);
    }
    .btn { display:inline-flex; align-items:center; gap:8px; padding:10px 22px; border-radius:10px; font-size:13px; font-weight:600; text-decoration:none; cursor:pointer; border:none; transition:var(--transition); font-family:'DM Sans',sans-serif; }
    .btn-primary { background:var(--emerald); color:var(--navy); box-shadow:0 4px 16px rgba(0,200,150,0.3); }
    .btn-primary:hover { background:var(--emerald-dk); transform:translateY(-1px); }
    .btn-ghost { background:var(--white); color:var(--text-main); border:1px solid rgba(0,0,0,0.1); }
    .btn-ghost:hover { border-color:var(--emerald); color:var(--emerald); }

    .divider-label {
        text-align: center; position: relative;
        font-size: 11px; color: var(--muted); font-weight: 700;
        letter-spacing: 2px; text-transform: uppercase;
        padding: 8px 0; margin: 4px 0;
    }
    .divider-label::before, .divider-label::after {
        content: ''; position: absolute; top: 50%;
        width: 40%; height: 1px; background: rgba(0,0,0,0.06);
    }
    .divider-label::before { left: 0; }
    .divider-label::after  { right: 0; }
    </style>
</head>
<body>

<div class="form-page">
    <div class="form-hero">
        <h1>Add New <span style="color:var(--emerald);">Student</span></h1>
        <p>Fill in the details below to enroll a new student into the system</p>
    </div>

    <g:form action="save" method="post">

        <!-- ── Personal Info ── -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-user"></i></div>
                <div>
                    <div class="sec-title">Personal Information</div>
                    <div class="sec-sub">Student's basic personal details</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid">
                    <div class="form-group">
                        <label>First Name <span class="required">*</span></label>
                        <input type="text" name="firstName" class="form-control" placeholder="e.g. Sara" required/>
                    </div>
                    <div class="form-group">
                        <label>Last Name <span class="required">*</span></label>
                        <input type="text" name="lastName" class="form-control" placeholder="e.g. Khan" required/>
                    </div>
                    <div class="form-group">
                        <label>Gender <span class="required">*</span></label>
                        <select name="gender" class="form-control" required>
                            <option value="">— Select —</option>
                            <option value="MALE">Male</option>
                            <option value="FEMALE">Female</option>
                            <option value="OTHER">Other</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Date of Birth</label>
                        <input type="date" name="dateOfBirth" class="form-control"/>
                    </div>
                    <div class="form-group">
                        <label>Blood Group</label>
                        <select name="bloodGroup" class="form-control">
                            <option value="">— Unknown —</option>
                            <g:each in="${['A+','A-','B+','B-','AB+','AB-','O+','O-']}" var="bg">
                                <option value="${bg}">${bg}</option>
                            </g:each>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Phone</label>
                        <input type="text" name="phone" class="form-control" placeholder="0300-0000000"/>
                    </div>
                    <div class="form-group span-2">
                        <label>Address</label>
                        <textarea name="address" class="form-control" placeholder="House #, Street, City..."></textarea>
                    </div>
                </div>
            </div>
        </div>

        <!-- ── Academic Info ── -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-graduation-cap"></i></div>
                <div>
                    <div class="sec-title">Academic Details</div>
                    <div class="sec-sub">Class assignment and admission info</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid">
                    <div class="form-group">
                        <label>Class / Section <span class="required">*</span></label>
                        <select name="schoolClassId" class="form-control" required>
                            <option value="">— Select Class —</option>
                            <g:each in="${classes}" var="c">
                                <option value="${c.id}">${c.name} - ${c.section} (${c.academicYear})</option>
                            </g:each>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Admission Date</label>
                        <input type="date" name="admissionDate" class="form-control"
                               value="${java.time.LocalDate.now()}"/>
                    </div>
                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" class="form-control">
                            <option value="ACTIVE" selected>Active</option>
                            <option value="INACTIVE">Inactive</option>
                        </select>
                    </div>
                </div>
            </div>
        </div>

        <!-- ── Login Account ── -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-lock"></i></div>
                <div>
                    <div class="sec-title">Login Account</div>
                    <div class="sec-sub">Student portal credentials</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid">
                    <div class="form-group">
                        <label>Username <span class="required">*</span></label>
                        <input type="text" name="username" class="form-control" placeholder="e.g. sara.khan" required/>
                        <span class="form-hint">Must be unique across all users</span>
                    </div>
                    <div class="form-group">
                        <label>Email <span class="required">*</span></label>
                        <input type="email" name="email" class="form-control" placeholder="sara@example.com" required/>
                    </div>
                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" class="form-control" placeholder="Leave blank for default"/>
                        <span class="form-hint">Default: <code>student123</code></span>
                    </div>
                </div>
            </div>
        </div>

        <!-- ── Guardian Info ── -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-people-roof"></i></div>
                <div>
                    <div class="sec-title">Guardian / Parent</div>
                    <div class="sec-sub">Emergency contact and guardian details</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid cols-3">
                    <div class="form-group">
                        <label>Guardian First Name</label>
                        <input type="text" name="guardian_firstName" class="form-control" placeholder="Muhammad"/>
                    </div>
                    <div class="form-group">
                        <label>Guardian Last Name</label>
                        <input type="text" name="guardian_lastName" class="form-control" placeholder="Ali"/>
                    </div>
                    <div class="form-group">
                        <label>Relationship</label>
                        <select name="guardian_relationship" class="form-control">
                            <option value="FATHER">Father</option>
                            <option value="MOTHER">Mother</option>
                            <option value="GUARDIAN">Guardian</option>
                            <option value="OTHER">Other</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Guardian Phone</label>
                        <input type="text" name="guardian_phone" class="form-control" placeholder="0300-0000000"/>
                    </div>
                    <div class="form-group">
                        <label>Guardian Email</label>
                        <input type="email" name="guardian_email" class="form-control" placeholder="parent@email.com"/>
                    </div>
                    <div class="form-group">
                        <label>Occupation</label>
                        <input type="text" name="guardian_occupation" class="form-control" placeholder="Business"/>
                    </div>
                </div>
            </div>
        </div>

        <!-- Actions -->
        <div class="form-actions" style="background:transparent; padding:0 0 10px;">
            <a href="${g.createLink(action:'list')}" class="btn btn-ghost">
                <i class="fa-solid fa-arrow-left"></i> Cancel
            </a>
            <button type="submit" class="btn btn-primary">
                <i class="fa-solid fa-user-plus"></i> Enroll Student
            </button>
        </div>

    </g:form>
</div>

</body>
</html>