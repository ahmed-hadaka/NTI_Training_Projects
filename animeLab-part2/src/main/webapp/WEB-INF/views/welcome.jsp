<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Welcome — AnimeLab</title>
    <style>
        :root {
            --bg: #f8fafc;
            --surface: #ffffff;
            --border: #e2e8f0;
            --text: #0f172a;
            --muted: #64748b;
            --primary: #4f46e5;
            --primary-hover: #4338ca;
            --primary-soft: #eef2ff;
            --radius: 14px;
            --shadow: 0 1px 3px rgba(15, 23, 42, 0.06), 0 8px 24px rgba(15, 23, 42, 0.04);
        }

        * { box-sizing: border-box; margin: 0; padding: 0; }

        body {
            font-family: system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
            background: var(--bg);
            color: var(--text);
            line-height: 1.6;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }

        .navbar {
            background: rgba(255, 255, 255, 0.9);
            backdrop-filter: blur(8px);
            border-bottom: 1px solid var(--border);
            position: sticky;
            top: 0;
            z-index: 10;
        }

        .nav-inner {
            max-width: 1040px;
            margin: 0 auto;
            padding: 0.9rem 1.25rem;
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 1rem;
            flex-wrap: wrap;
        }

        .brand {
            font-weight: 800;
            font-size: 1.15rem;
            color: var(--text);
            text-decoration: none;
            letter-spacing: -0.02em;
            display: inline-flex;
            align-items: center;
            gap: 0.5rem;
        }

        .brand-dot {
            width: 10px;
            height: 10px;
            border-radius: 999px;
            background: var(--primary);
        }

        .nav-links {
            display: flex;
            align-items: center;
            gap: 0.35rem;
            flex-wrap: wrap;
        }

        .nav-links a {
            text-decoration: none;
            color: var(--muted);
            font-weight: 500;
            font-size: 0.92rem;
            padding: 0.45rem 0.8rem;
            border-radius: 8px;
            transition: background 0.15s, color 0.15s;
        }

        .nav-links a:hover,
        .nav-links a.active {
            background: var(--primary-soft);
            color: var(--primary);
        }

        .container {
            max-width: 1040px;
            width: 100%;
            margin: 0 auto;
            padding: 3.5rem 1.25rem;
            flex: 1;
        }

        .hero {
            background: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            box-shadow: var(--shadow);
            padding: 3.5rem 2.5rem;
            text-align: center;
        }

        .badge {
            display: inline-block;
            background: var(--primary-soft);
            color: var(--primary);
            font-size: 0.8rem;
            font-weight: 600;
            padding: 0.3rem 0.8rem;
            border-radius: 999px;
            margin-bottom: 1.25rem;
        }

        .hero h1 {
            font-size: clamp(2rem, 4vw, 2.85rem);
            font-weight: 800;
            letter-spacing: -0.03em;
            line-height: 1.15;
            margin-bottom: 1rem;
        }

        .hero p {
            color: var(--muted);
            font-size: 1.08rem;
            max-width: 560px;
            margin: 0 auto 2rem;
        }

        .actions {
            display: flex;
            justify-content: center;
            gap: 0.85rem;
            flex-wrap: wrap;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 0.72rem 1.35rem;
            border-radius: 10px;
            font-size: 0.95rem;
            font-weight: 600;
            text-decoration: none;
            border: 1px solid transparent;
            cursor: pointer;
            transition: transform 0.1s, background 0.15s, border-color 0.15s;
        }

        .btn:active { transform: translateY(1px); }

        .btn-primary {
            background: var(--primary);
            color: #ffffff;
        }

        .btn-primary:hover { background: var(--primary-hover); }

        .btn-secondary {
            background: #ffffff;
            color: var(--text);
            border-color: var(--border);
        }

        .btn-secondary:hover { background: #f1f5f9; }

        .features {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 1.25rem;
            margin-top: 1.75rem;
        }

        .feature-card {
            background: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            padding: 1.5rem;
            box-shadow: 0 1px 2px rgba(15, 23, 42, 0.04);
        }

        .feature-card h3 {
            font-size: 1rem;
            margin-bottom: 0.4rem;
        }

        .feature-card p {
            font-size: 0.92rem;
            color: var(--muted);
        }

        footer {
            text-align: center;
            color: var(--muted);
            font-size: 0.85rem;
            padding: 1.5rem 1rem;
        }

        @media (max-width: 768px) {
            .features { grid-template-columns: 1fr; }
            .hero { padding: 2.5rem 1.5rem; }
            .container { padding: 2rem 1rem; }
        }
    </style>
</head>
<body>
<header class="navbar">
    <div class="nav-inner">
        <a class="brand" href="<%= ctx %>/">
            <span class="brand-dot"></span>
            AnimeLab
        </a>
        <nav class="nav-links">
            <a class="active" href="<%= ctx %>/">Home</a>
            <a href="<%= ctx %>/animes">Animes</a>
            <a href="<%= ctx %>/animes/new">Add Anime</a>
            <a href="<%= ctx %>/about">About</a>
        </nav>
    </div>
</header>

<main class="container">
    <section class="hero">
        <span class="badge">Spring MVC 7 &bull; Jakarta Validation &bull; JPA</span>
        <h1>Manage your anime collection cleanly.</h1>
        <p>Browse entries, inspect details, add new titles with server-side validation, and keep your catalog organized in one fast, responsive workspace.</p>
        <div class="actions">
            <a class="btn btn-primary" href="<%= ctx %>/animes">Browse Animes</a>
            <a class="btn btn-secondary" href="<%= ctx %>/animes/new">+ Add New Anime</a>
        </div>
    </section>

    <section class="features">
        <div class="feature-card">
            <h3>Fast Listing</h3>
            <p>View every saved anime record with instant navigation to full details and delete actions.</p>
        </div>
        <div class="feature-card">
            <h3>Safe Form Binding</h3>
            <p>Protected with <code>@InitBinder</code> allowlisting so only valid form fields are bound on create.</p>
        </div>
        <div class="feature-card">
            <h3>Clear Feedback</h3>
            <p>Flash banners confirm saves and deletions, while validation errors stay easy to read.</p>
        </div>
    </section>
</main>

<footer>
    AnimeLab &bull; Spring Framework 7
</footer>
</body>
</html>
