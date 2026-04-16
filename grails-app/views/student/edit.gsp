<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Edit — ${student.user?.fullName}</title>
    <meta name="layout" content="main"/>
    <style>
    .form-page { max-width: 860px; }
    .form-card { background:var(--white); border-radius:var(--radius); box-shadow:var(--shadow-sm); border:1px solid rgba(0,0,0,0.05); overflow:hidden; margin-bottom:20px; animation:fadeUp 0.4s ease both; }
    .form-section-header { display:flex; align-items:center; gap:10px; padding:16px 22px; border-bottom:1px solid rgba(0,0,0,0.05); background:rgba(0,0,0,0.01); }
    .sec-icon { width:32px; height:32px; border-radius:8px; background:var(--emerald-gl); color:var(--emerald); display:flex; align-items:center; justify-content:center; font-size:14px; }
    .sec-title { font-size:14px; font-weight:700; }
    .sec-sub   { font-size:12px; color:var(--muted); }
    .form-body { padding:22px; }
    .form-grid { display:grid; grid-template-columns:1fr 1fr; gap:18px; }
    .form-group { display:flex; flex-direction:column; gap:6px; }
    .form-group.span-2 { grid-column:span 2; }
    label { font-size:12px; font-weight:700; color:var(--text-sub); text-transform:uppercase; letter-spacing:0.5px; }
    .form-control { padding:10px 14px; border-radius:10px; border:1px solid rgba(0,0,0,0.1); font-family:'DM Sans',sans-serif; font-size:14px; color:var(--text-main); background:var(--white); transition:var(--transition); outline:none; }
    .form-control:focus { border-color:var(--emerald); box-shadow:0 0 0 3px rgba(0,200,150,0.1); }
    textarea.form-control { resize:vertical; min-height:80px; }
    .form-actions { display:flex; align-items:center; justify-content:flex-end; gap:12px; padding-bottom:10px; }
    .btn { display:inline-flex; align-items:center; gap:8px; padding:10px 22px; border-radius:10px; font-size:13px; font-weight:600; text-decoration:none; cursor:pointer; border:none; transition:var(--transition); font-family:'DM Sans',sans-serif; }
    .btn-primary { background:var(--emerald); color:var(--navy); box-shadow:0 4px 16px rgba(0,200,150,0.3); }
    .btn-primary:hover { background:var(--emerald-dk); }
    .btn-ghost { background:var(--white); color:var(--text-main); border:1px solid rgba(0,0,0,0.1); }
    .btn-ghost:hover { border-color:var(--emerald); color:var(--emerald); }
    .edit-banner { display:flex; align-items:center; gap:12px; background:rgba(245,166,35,0.08); border:1px solid rgba(245,166,35,0.2); border-radius:10px; padding:12px 16px; margin-bottom:20px; font-size:13px; color:var(--gold); animation:fadeUp 0.3s ease both; }
    </style>
</head>
<body>

<div class="form-page">
    <div style="display:flex; align-items:center; justify-content:space-between; margin-bottom:20px; animation:fadeUp 0.3s ease both;">
        <div>
            <h1 style="font-family:'Playfair Display',serif; font-size:22px; font-weight:700;">
                Edit <span style="color:var(--emerald);">Student</span>
            </h1>
            <p style="font-size:13px; color:var(--muted); margin-top:3px;">
                Modifying: <strong>${student.user?.fullName}</strong>
                <span style="font-family:'JetBrains Mono',monospace; font-size:11px; color:var(--muted);">(${student.studentId})</span>
            </p>
        </div>
        <a href="${g.createLink(action:'show', id:student.id)}" class="btn btn-ghost">
            <i class="fa-solid fa-arrow-left"></i> Back to Profile
        </a>
    </div>

    <div class="edit-banner">
        <i class="fa-solid fa-triangle-exclamation"></i>
        Changes here will immediately update the student's profile and login access.
    </div>

    <g:form action="update" method="post">
        <input type="hidden" name="id" value="${student.id}"/>

        <!-- Personal Info -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-user"></i></div>
                <div>
                    <div class="sec-title">Personal Information</div>
                    <div class="sec-sub">Update name, contact, and personal details</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid">
                    <div class="form-group">
                        <label>First Name</label>
                        <input type="text" name="firstName" class="form-control" value="${student.user?.firstName}" required/>
                    </div>
                    <div class="form-group">
                        <label>Last Name</label>
                        <input type="text" name="lastName" class="form-control" value="${student.user?.lastName}" required/>
                    </div>
                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email" class="form-control" value="${student.user?.email}" required/>
                    </div>
                    <div class="form-group">
                        <label>Phone</label>
                        <input type="text" name="phone" class="form-control" value="${student.user?.phone}"/>
                    </div>
                    <div class="form-group">
                        <label>Gender</label>
                        <select name="gender" class="form-control">
                            <option value="MALE"   ${student.gender == 'MALE'   ? 'selected' : ''}>Male</option>
                            <option value="FEMALE" ${student.gender == 'FEMALE' ? 'selected' : ''}>Female</option>
                            <option value="OTHER"  ${student.gender == 'OTHER'  ? 'selected' : ''}>Other</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Blood Group</label>
                        <select name="bloodGroup" class="form-control">
                            <option value="">— Unknown —</option>
                            <g:each in="${['A+','A-','B+','B-','AB+','AB-','O+','O-']}" var="bg">
                                <option value="${bg}" ${student.bloodGroup == bg ? 'selected' : ''}>${bg}</option>
                            </g:each>
                        </select>
                    </div>
                    <div class="form-group span-2">
                        <label>Address</label>
                        <textarea name="address" class="form-control">${student.address}</textarea>
                    </div>
                </div>
            </div>
        </div>

        <!-- Academic -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-graduation-cap"></i></div>
                <div>
                    <div class="sec-title">Academic Details</div>
                </div>
            </div>
            <div class="form-body">
                <div class="form-grid">
                    <div class="form-group">
                        <label>Class</label>
                        <select name="schoolClassId" class="form-control">
                            <option value="">— Not Assigned —</option>
                            <g:each in="${classes}" var="c">
                                <option value="${c.id}" ${student.schoolClass?.id == c.id ? 'selected' : ''}>
                                    ${c.name} - ${c.section} (${c.academicYear})
                                </option>
                            </g:each>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" class="form-control">
                            <option value="ACTIVE"    ${student.status == 'ACTIVE'    ? 'selected' : ''}>Active</option>
                            <option value="INACTIVE"  ${student.status == 'INACTIVE'  ? 'selected' : ''}>Inactive</option>
                            <option value="GRADUATED" ${student.status == 'GRADUATED' ? 'selected' : ''}>Graduated</option>
                            <option value="SUSPENDED" ${student.status == 'SUSPENDED' ? 'selected' : ''}>Suspended</option>
                        </select>
                    </div>
                </div>
            </div>
        </div>

        <!-- Guardian Info -->
        <div class="form-card">
            <div class="form-section-header">
                <div class="sec-icon"><i class="fa-solid fa-people-roof"></i></div>
                <div>
                    <div class="sec-title">Guardian / Parent</div>
                    <div class="sec-sub">Update guardian contact details</div>
                </div>
            </div>
            <div class="form-body">
                <g:if test="${student.guardian}">
                    <input type="hidden" name="guardianId" value="${student.guardian.id}"/>
                    <div class="form-grid">
                        <div class="form-group">
                            <label>Guardian First Name</label>
                            <input type="text" name="guardian_firstName" class="form-control"
                                   value="${student.guardian.firstName}"/>
                        </div>
                        <div class="form-group">
                            <label>Guardian Last Name</label>
                            <input type="text" name="guardian_lastName" class="form-control"
                                   value="${student.guardian.lastName}"/>
                        </div>
                        <div class="form-group">
                            <label>Phone</label>
                            <input type="text" name="guardian_phone" class="form-control"
                                   value="${student.guardian.phone}"/>
                        </div>
                        <div class="form-group">
                            <label>Email</label>
                            <input type="email" name="guardian_email" class="form-control"
                                   value="${student.guardian.email}"/>
                        </div>
                        <div class="form-group">
                            <label>Relationship</label>
                            <select name="guardian_relationship" class="form-control">
                                <option value="FATHER"   ${student.guardian.relationship == 'FATHER'   ? 'selected' : ''}>Father</option>
                                <option value="MOTHER"   ${student.guardian.relationship == 'MOTHER'   ? 'selected' : ''}>Mother</option>
                                <option value="GUARDIAN" ${student.guardian.relationship == 'GUARDIAN' ? 'selected' : ''}>Guardian</option>
                                <option value="OTHER"    ${student.guardian.relationship == 'OTHER'    ? 'selected' : ''}>Other</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label>Occupation</label>
                            <input type="text" name="guardian_occupation" class="form-control"
                                   value="${student.guardian.occupation}"/>
                        </div>
                    </div>
                </g:if>
                <g:else>
                    <div style="text-align:center; padding:20px; color:var(--muted); font-size:13px;">
                        <i class="fa-solid fa-people-roof" style="font-size:24px; display:block; margin-bottom:8px; opacity:0.3;"></i>
                        No guardian linked.
                        <div style="margin-top:12px; display:grid; grid-template-columns:1fr 1fr; gap:14px; text-align:left;">
                            <div class="form-group">
                                <label>First Name</label>
                                <input type="text" name="guardian_firstName" class="form-control" placeholder="Muhammad"/>
                            </div>
                            <div class="form-group">
                                <label>Last Name</label>
                                <input type="text" name="guardian_lastName" class="form-control" placeholder="Ali"/>
                            </div>
                            <div class="form-group">
                                <label>Phone</label>
                                <input type="text" name="guardian_phone" class="form-control"/>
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
                        </div>
                    </div>
                </g:else>
            </div>
        </div>

        <div class="form-actions">
            <a href="${g.createLink(action:'list')}" class="btn btn-ghost">Cancel</a>
            <button type="submit" class="btn btn-primary">
                <i class="fa-solid fa-floppy-disk"></i> Save Changes
            </button>
        </div>
    </g:form>
</div>

</body>
</html>