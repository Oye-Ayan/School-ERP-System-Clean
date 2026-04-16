<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title><g:layoutTitle default="EduCore ERP"/></title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=DM+Sans:ital,opsz,wght@0,9..40,300;0,9..40,400;0,9..40,500;0,9..40,600;0,9..40,700;1,9..40,300&family=Playfair+Display:wght@600;700&family=JetBrains+Mono:wght@400;500&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    <style>
    *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }

    :root {
        --navy:       #080F2A;
        --navy-mid:   #0D1B3E;
        --navy-light: #162248;
        --navy-hover: #1C2D5A;
        --emerald:    #00C896;
        --emerald-dk: #00A87E;
        --emerald-gl: rgba(0,200,150,0.12);
        --gold:       #F5A623;
        --rose:       #FF4D6D;
        --sky:        #38BDF8;
        --white:      #FFFFFF;
        --off-white:  #F7F9FC;
        --muted:      #8A99B8;
        --border:     rgba(255,255,255,0.07);
        --card-bg:    #FFFFFF;
        --text-main:  #111827;
        --text-sub:   #6B7280;
        --sidebar-w:  260px;
        --topbar-h:   64px;
        --radius:     14px;
        --shadow-sm:  0 1px 4px rgba(0,0,0,0.06);
        --shadow-md:  0 4px 24px rgba(0,0,0,0.09);
        --shadow-lg:  0 12px 48px rgba(0,0,0,0.14);
        --transition: all 0.22s cubic-bezier(0.4,0,0.2,1);
    }

    html, body { height: 100%; font-family: 'DM Sans', sans-serif; background: var(--off-white); color: var(--text-main); }

    /* ── SIDEBAR ─────────────────────────────────── */
    .sidebar {
        position: fixed; top: 0; left: 0; bottom: 0;
        width: var(--sidebar-w);
        background: var(--navy);
        display: flex; flex-direction: column;
        z-index: 100;
        overflow: hidden;
    }
    .sidebar::before {
        content: '';
        position: absolute; top: -120px; right: -80px;
        width: 300px; height: 300px;
        background: radial-gradient(circle, rgba(0,200,150,0.18) 0%, transparent 70%);
        pointer-events: none;
    }

    .sidebar-brand {
        display: flex; align-items: center; gap: 12px;
        padding: 22px 24px 20px;
        border-bottom: 1px solid var(--border);
    }
    .brand-icon {
        width: 38px; height: 38px; border-radius: 10px;
        background: linear-gradient(135deg, var(--emerald), var(--emerald-dk));
        display: flex; align-items: center; justify-content: center;
        font-size: 18px; color: var(--navy); font-weight: 700;
        flex-shrink: 0; box-shadow: 0 4px 16px rgba(0,200,150,0.4);
    }
    .brand-text .name {
        font-family: 'Playfair Display', serif;
        font-size: 18px; color: var(--white); font-weight: 700;
        line-height: 1;
    }
    .brand-text .sub {
        font-size: 10px; color: var(--emerald);
        letter-spacing: 2px; text-transform: uppercase; margin-top: 3px;
    }

    .sidebar-nav { flex: 1; overflow-y: auto; padding: 16px 0; }
    .sidebar-nav::-webkit-scrollbar { width: 0; }

    .nav-section-label {
        font-size: 10px; font-weight: 600; color: var(--muted);
        letter-spacing: 2px; text-transform: uppercase;
        padding: 16px 24px 8px;
    }

    .nav-item {
        display: flex; align-items: center; gap: 12px;
        padding: 10px 20px; margin: 2px 10px;
        border-radius: 10px;
        color: var(--muted);
        text-decoration: none;
        font-size: 14px; font-weight: 500;
        transition: var(--transition);
        position: relative;
    }
    .nav-item:hover {
        background: var(--navy-hover);
        color: var(--white);
    }
    .nav-item.active {
        background: var(--emerald-gl);
        color: var(--emerald);
        border: 1px solid rgba(0,200,150,0.2);
    }
    .nav-item.active::before {
        content: '';
        position: absolute; left: 0; top: 50%;
        transform: translateY(-50%);
        width: 3px; height: 60%;
        background: var(--emerald);
        border-radius: 0 4px 4px 0;
        left: -10px;
    }
    .nav-item .icon {
        width: 32px; height: 32px; border-radius: 8px;
        display: flex; align-items: center; justify-content: center;
        font-size: 14px; flex-shrink: 0;
        background: rgba(255,255,255,0.05);
        transition: var(--transition);
    }
    .nav-item.active .icon { background: rgba(0,200,150,0.2); }
    .nav-item:hover .icon  { background: rgba(255,255,255,0.1); }
    .nav-badge {
        margin-left: auto; font-size: 10px; font-weight: 700;
        background: var(--emerald); color: var(--navy);
        padding: 2px 7px; border-radius: 20px;
    }

    .sidebar-footer {
        padding: 16px; border-top: 1px solid var(--border);
    }
    .user-card {
        display: flex; align-items: center; gap: 10px;
        padding: 10px 12px; border-radius: 10px;
        background: var(--navy-light); cursor: pointer;
        transition: var(--transition);
    }
    .user-card:hover { background: var(--navy-hover); }
    .user-avatar {
        width: 36px; height: 36px; border-radius: 50%;
        background: linear-gradient(135deg, var(--emerald), var(--sky));
        display: flex; align-items: center; justify-content: center;
        font-size: 13px; font-weight: 700; color: var(--navy);
        flex-shrink: 0;
    }
    .user-info .uname { font-size: 13px; font-weight: 600; color: var(--white); }
    .user-info .urole { font-size: 11px; color: var(--muted); }

    /* ── TOPBAR ──────────────────────────────────── */
    .topbar {
        position: fixed; top: 0;
        left: var(--sidebar-w); right: 0;
        height: var(--topbar-h);
        background: rgba(247,249,252,0.92);
        backdrop-filter: blur(12px);
        border-bottom: 1px solid rgba(0,0,0,0.07);
        display: flex; align-items: center;
        padding: 0 28px; gap: 16px;
        z-index: 90;
    }
    .topbar-title {
        font-family: 'Playfair Display', serif;
        font-size: 20px; font-weight: 700; color: var(--text-main);
        flex: 1;
    }
    .topbar-title span { color: var(--emerald); }

    .search-box {
        display: flex; align-items: center; gap: 8px;
        background: var(--white);
        border: 1px solid rgba(0,0,0,0.08);
        border-radius: 10px; padding: 8px 14px;
        width: 240px; transition: var(--transition);
        box-shadow: var(--shadow-sm);
    }
    .search-box:focus-within {
        border-color: var(--emerald);
        box-shadow: 0 0 0 3px rgba(0,200,150,0.12);
    }
    .search-box input {
        border: none; outline: none; background: transparent;
        font-family: 'DM Sans', sans-serif;
        font-size: 13px; color: var(--text-main); width: 100%;
    }
    .search-box i { color: var(--muted); font-size: 13px; }

    .topbar-actions { display: flex; align-items: center; gap: 8px; }
    .topbar-btn {
        width: 38px; height: 38px; border-radius: 10px;
        background: var(--white); border: 1px solid rgba(0,0,0,0.08);
        display: flex; align-items: center; justify-content: center;
        cursor: pointer; color: var(--muted); font-size: 14px;
        transition: var(--transition); position: relative;
        box-shadow: var(--shadow-sm);
    }
    .topbar-btn:hover { border-color: var(--emerald); color: var(--emerald); }
    .notif-dot {
        position: absolute; top: 7px; right: 7px;
        width: 7px; height: 7px; border-radius: 50%;
        background: var(--rose); border: 2px solid var(--off-white);
    }

    /* ── MAIN CONTENT ────────────────────────────── */
    .main-content {
        margin-left: var(--sidebar-w);
        padding-top: var(--topbar-h);
        min-height: 100vh;
    }
    .page-body { padding: 28px; }

    /* ── STAT CARDS ──────────────────────────────── */
    .stats-grid {
        display: grid;
        grid-template-columns: repeat(4, 1fr);
        gap: 20px; margin-bottom: 28px;
    }
    .stat-card {
        background: var(--card-bg);
        border-radius: var(--radius);
        padding: 22px 24px;
        box-shadow: var(--shadow-sm);
        border: 1px solid rgba(0,0,0,0.05);
        position: relative; overflow: hidden;
        transition: var(--transition);
        animation: fadeUp 0.5s ease both;
    }
    .stat-card:hover {
        transform: translateY(-3px);
        box-shadow: var(--shadow-md);
    }
    .stat-card::after {
        content: '';
        position: absolute; bottom: 0; left: 0; right: 0;
        height: 3px;
    }
    .stat-card.emerald::after { background: var(--emerald); }
    .stat-card.gold::after    { background: var(--gold); }
    .stat-card.rose::after    { background: var(--rose); }
    .stat-card.sky::after     { background: var(--sky); }

    .stat-card:nth-child(1) { animation-delay: 0.05s; }
    .stat-card:nth-child(2) { animation-delay: 0.10s; }
    .stat-card:nth-child(3) { animation-delay: 0.15s; }
    .stat-card:nth-child(4) { animation-delay: 0.20s; }

    .stat-top { display: flex; align-items: flex-start; justify-content: space-between; margin-bottom: 16px; }
    .stat-icon {
        width: 44px; height: 44px; border-radius: 12px;
        display: flex; align-items: center; justify-content: center;
        font-size: 18px;
    }
    .stat-icon.emerald { background: rgba(0,200,150,0.12); color: var(--emerald); }
    .stat-icon.gold    { background: rgba(245,166,35,0.12); color: var(--gold); }
    .stat-icon.rose    { background: rgba(255,77,109,0.12); color: var(--rose); }
    .stat-icon.sky     { background: rgba(56,189,248,0.12); color: var(--sky); }

    .stat-trend {
        font-size: 11px; font-weight: 600;
        padding: 3px 8px; border-radius: 20px;
    }
    .stat-trend.up   { background: rgba(0,200,150,0.1); color: var(--emerald); }
    .stat-trend.down { background: rgba(255,77,109,0.1); color: var(--rose); }

    .stat-value {
        font-family: 'Playfair Display', serif;
        font-size: 34px; font-weight: 700;
        color: var(--text-main); line-height: 1;
        margin-bottom: 4px;
    }
    .stat-label { font-size: 13px; color: var(--text-sub); font-weight: 500; }

    /* ── CONTENT GRID ─────────────────────────────── */
    .content-grid {
        display: grid;
        grid-template-columns: 1fr 360px;
        gap: 20px;
    }

    /* ── CARDS ─────────────────────────────────────── */
    .card {
        background: var(--card-bg);
        border-radius: var(--radius);
        box-shadow: var(--shadow-sm);
        border: 1px solid rgba(0,0,0,0.05);
        overflow: hidden;
        animation: fadeUp 0.5s ease 0.25s both;
    }
    .card-header {
        display: flex; align-items: center; justify-content: space-between;
        padding: 18px 22px;
        border-bottom: 1px solid rgba(0,0,0,0.05);
    }
    .card-title {
        font-size: 15px; font-weight: 700; color: var(--text-main);
        display: flex; align-items: center; gap: 8px;
    }
    .card-title i { color: var(--emerald); }
    .card-action {
        font-size: 12px; color: var(--emerald); font-weight: 600;
        text-decoration: none; padding: 5px 12px;
        border: 1px solid rgba(0,200,150,0.3);
        border-radius: 20px; transition: var(--transition);
    }
    .card-action:hover { background: var(--emerald-gl); }

    /* ── TABLE ─────────────────────────────────────── */
    .data-table { width: 100%; border-collapse: collapse; }
    .data-table th {
        padding: 10px 16px; text-align: left;
        font-size: 11px; font-weight: 700; color: var(--muted);
        text-transform: uppercase; letter-spacing: 1px;
        background: rgba(0,0,0,0.02);
        border-bottom: 1px solid rgba(0,0,0,0.05);
    }
    .data-table td {
        padding: 13px 16px;
        font-size: 13px; color: var(--text-main);
        border-bottom: 1px solid rgba(0,0,0,0.04);
        transition: var(--transition);
    }
    .data-table tr:last-child td { border-bottom: none; }
    .data-table tbody tr:hover td { background: rgba(0,200,150,0.03); }

    .avatar-sm {
        width: 32px; height: 32px; border-radius: 50%;
        background: linear-gradient(135deg, var(--emerald), var(--sky));
        display: inline-flex; align-items: center; justify-content: center;
        font-size: 12px; font-weight: 700; color: var(--navy);
        margin-right: 8px; vertical-align: middle;
    }
    .badge {
        display: inline-block; font-size: 11px; font-weight: 600;
        padding: 3px 9px; border-radius: 20px;
    }
    .badge-success { background: rgba(0,200,150,0.1); color: var(--emerald); }
    .badge-warning { background: rgba(245,166,35,0.1); color: var(--gold); }
    .badge-danger  { background: rgba(255,77,109,0.1); color: var(--rose); }
    .badge-info    { background: rgba(56,189,248,0.1); color: var(--sky); }

    /* ── ANNOUNCEMENT ──────────────────────────────── */
    .announcement-item {
        padding: 14px 20px;
        border-bottom: 1px solid rgba(0,0,0,0.05);
        transition: var(--transition);
    }
    .announcement-item:last-child { border-bottom: none; }
    .announcement-item:hover { background: rgba(0,200,150,0.03); }
    .ann-title { font-size: 13px; font-weight: 600; color: var(--text-main); margin-bottom: 4px; }
    .ann-meta  { font-size: 11px; color: var(--muted); display: flex; gap: 10px; align-items: center; }
    .ann-priority {
        display: inline-block; font-size: 10px; font-weight: 700;
        padding: 2px 7px; border-radius: 20px; text-transform: uppercase;
        letter-spacing: 1px;
    }
    .ann-priority.HIGH   { background: rgba(255,77,109,0.1); color: var(--rose); }
    .ann-priority.MEDIUM { background: rgba(245,166,35,0.1); color: var(--gold); }
    .ann-priority.LOW    { background: rgba(56,189,248,0.1); color: var(--sky); }
    .ann-priority.URGENT { background: rgba(255,77,109,0.2); color: var(--rose); }

    /* ── QUICK ACTIONS ─────────────────────────────── */
    .quick-actions { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; padding: 16px; }
    .quick-btn {
        display: flex; flex-direction: column; align-items: center;
        gap: 8px; padding: 14px 10px;
        background: var(--off-white); border-radius: 10px;
        text-decoration: none; color: var(--text-main);
        font-size: 12px; font-weight: 600; text-align: center;
        transition: var(--transition); border: 1px solid transparent;
    }
    .quick-btn:hover {
        background: var(--emerald-gl);
        border-color: rgba(0,200,150,0.3);
        color: var(--emerald);
    }
    .quick-btn i {
        font-size: 20px; width: 40px; height: 40px;
        border-radius: 10px; display: flex; align-items: center;
        justify-content: center; background: var(--white);
        box-shadow: var(--shadow-sm); color: var(--emerald);
    }

    /* ── CALENDAR STRIP ─────────────────────────────── */
    .cal-strip {
        display: flex; gap: 6px; padding: 14px 20px;
        overflow-x: auto; scrollbar-width: none;
    }
    .cal-day {
        display: flex; flex-direction: column; align-items: center;
        gap: 4px; padding: 8px 12px; border-radius: 10px;
        cursor: pointer; min-width: 46px; transition: var(--transition);
        border: 1px solid transparent;
    }
    .cal-day:hover { background: var(--off-white); }
    .cal-day.today {
        background: var(--navy); color: var(--white);
    }
    .cal-day-name { font-size: 10px; font-weight: 600; text-transform: uppercase; color: var(--muted); }
    .cal-day.today .cal-day-name { color: var(--emerald); }
    .cal-day-num  { font-size: 16px; font-weight: 700; }

    /* ── FEE METER ──────────────────────────────────── */
    .fee-meter { padding: 16px 20px; }
    .fee-label { display: flex; justify-content: space-between; margin-bottom: 8px; font-size: 13px; }
    .fee-label .amount { font-weight: 700; color: var(--emerald); font-family: 'JetBrains Mono', monospace; }
    .progress-track {
        height: 8px; background: rgba(0,0,0,0.06);
        border-radius: 99px; overflow: hidden;
    }
    .progress-fill {
        height: 100%; border-radius: 99px;
        background: linear-gradient(90deg, var(--emerald), var(--sky));
        transition: width 1s cubic-bezier(0.4,0,0.2,1);
    }

    /* ── ANIMATIONS ─────────────────────────────────── */
    @keyframes fadeUp {
        from { opacity: 0; transform: translateY(18px); }
        to   { opacity: 1; transform: translateY(0); }
    }
    @keyframes pulse { 0%, 100% { opacity: 1; } 50% { opacity: 0.6; } }

    /* ── SCROLLBAR ──────────────────────────────────── */
    ::-webkit-scrollbar { width: 5px; }
    ::-webkit-scrollbar-track { background: transparent; }
    ::-webkit-scrollbar-thumb { background: rgba(0,0,0,0.12); border-radius: 99px; }

    /* ── RESPONSIVE ─────────────────────────────────── */
    @media (max-width: 1200px) {
        .stats-grid { grid-template-columns: repeat(2, 1fr); }
        .content-grid { grid-template-columns: 1fr; }
    }
    @media (max-width: 768px) {
        .sidebar { transform: translateX(-100%); }
        .main-content { margin-left: 0; }
        .stats-grid { grid-template-columns: 1fr 1fr; }
        .search-box { display: none; }
    }
    </style>
    <g:layoutHead/>
</head>
<body>

<!-- ═══════════════ SIDEBAR ═══════════════ -->
<aside class="sidebar">
    <div class="sidebar-brand">
        <div class="brand-icon">E</div>
        <div class="brand-text">
            <div class="name">EduCore</div>
            <div class="sub">School ERP</div>
        </div>
    </div>

    <nav class="sidebar-nav">
        <div class="nav-section-label">Main</div>

        <a href="/" class="nav-item ${controllerName == 'dashboard' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-house-chimney"></i></span>
            Dashboard
        </a>

        <div class="nav-section-label">Academics</div>

        <a href="/student" class="nav-item ${controllerName == 'student' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-user-graduate"></i></span>
            Students
            %{--<span class="nav-badge">•</span>--}%
        </a>
        <a href="/teacher" class="nav-item ${controllerName == 'teacher' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-chalkboard-user"></i></span>
            Teachers
        </a>
        <a href="/schoolClass" class="nav-item ${controllerName == 'schoolClass' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-door-open"></i></span>
            Classes
        </a>
        <a href="/subject" class="nav-item ${controllerName == 'subject' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-book-open"></i></span>
            Subjects
        </a>
        <a href="/timetable" class="nav-item ${controllerName == 'timetable' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-calendar-days"></i></span>
            Timetable
        </a>

        <div class="nav-section-label">Operations</div>

        <a href="/attendance" class="nav-item ${controllerName == 'attendance' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-clipboard-check"></i></span>
            Attendance
        </a>
        <a href="/grade" class="nav-item ${controllerName == 'grade' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-star-half-stroke"></i></span>
            Grades
        </a>
        <a href="/feePayment" class="nav-item ${controllerName == 'feePayment' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-money-bill-trend-up"></i></span>
            Fee Management
        </a>
        <a href="/announcement" class="nav-item ${controllerName == 'announcement' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-bullhorn"></i></span>
            Announcements
        </a>

        <div class="nav-section-label">System</div>

        <a href="/user" class="nav-item ${controllerName == 'user' ? 'active' : ''}">
            <span class="icon"><i class="fa-solid fa-users-gear"></i></span>
            Users & Roles
        </a>
        <a href="#" class="nav-item">
            <span class="icon"><i class="fa-solid fa-gear"></i></span>
            Settings
        </a>
    </nav>

    <div class="sidebar-footer">
        <div class="user-card">
            <div class="user-avatar">SA</div>
            <div class="user-info">
                <div class="uname">System Admin</div>
                <div class="urole">Administrator</div>
            </div>
            <i class="fa-solid fa-ellipsis-vertical" style="margin-left:auto; color: var(--muted); font-size:13px;"></i>
        </div>
    </div>
</aside>

<!-- ═══════════════ TOPBAR ═══════════════ -->
<header class="topbar">
    <div class="topbar-title"><g:layoutTitle default="Dashboard"/> <span>—</span></div>

    <div class="search-box">
        <i class="fa-solid fa-magnifying-glass"></i>
        <input type="text" placeholder="Search students, teachers..."/>
    </div>

    <div class="topbar-actions">
        <div class="topbar-btn">
            <i class="fa-regular fa-bell"></i>
            <span class="notif-dot"></span>
        </div>
        <div class="topbar-btn">
            <i class="fa-regular fa-envelope"></i>
        </div>
        <div class="topbar-btn">
            <i class="fa-solid fa-expand"></i>
        </div>
    </div>
</header>

<!-- ═══════════════ PAGE CONTENT ═══════════════ -->
<main class="main-content">
    <div class="page-body">
        <g:layoutBody/>
    </div>
</main>

<script>
    // Fullscreen toggle
    document.querySelector('.fa-expand')?.closest('.topbar-btn')?.addEventListener('click', () => {
        document.fullscreenElement ? document.exitFullscreen() : document.documentElement.requestFullscreen();
    });

    // Animate stat numbers
    document.querySelectorAll('.stat-value[data-count]').forEach(el => {
        const target = parseInt(el.dataset.count);
        let current = 0;
        const step = Math.ceil(target / 40);
        const timer = setInterval(() => {
            current = Math.min(current + step, target);
            el.textContent = current.toLocaleString();
            if (current >= target) clearInterval(timer);
        }, 30);
    });
</script>

</body>
</html>