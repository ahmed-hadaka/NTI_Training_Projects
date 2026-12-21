<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>About — AnimeLab</title>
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
            max-width: 820px;
            width: 100%;
            margin: 0 auto;
            padding: 2.5rem 1.25rem;
            flex: 1;
        }

        .card {
            background: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            box-shadow: var(--shadow);
            padding: 2.25rem;
        }

        h1 {
            font-size: 1.85rem;
            font-weight: 800;
            letter-spacing: -0.02em;
            margin-bottom: 0.75rem;
        }

        .lead {
            color: var(--muted);
            font-size: 1.02rem;
            margin-bottom: 1.75rem;
        }

        .stack-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 1rem;
            margin-bottom: 2rem;
        }

        .stack-item {
            border: 1px solid var(--border);
            border-radius: 10px;
            padding: 1rem 1.15rem;
            background: #f8fafc;
        }

        .stack-item strong {
            display: block;
            font-size: 0.95rem;
            margin-bottom: 0.2rem;
        }

        .stack-item span {
            color: var(--muted);
            font-size: 0.88rem;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 0.65rem 1.2rem;
            border-radius: 10px;
            font-size: 0.92rem;
            font-weight: 600;
            text-decoration: none;
            background: var(--primary);
            color: #ffffff;
            transition: background 0.15s;
        }

        .btn:hover { background: var(--primary-hover); }

        footer {
            text-align: center;
            color: var(--muted);
            font-size: 0.85rem;
            padding: 1.5rem 1rem;
        }

        @media (max-width: 640px) {
            .stack-grid { grid-template-columns: 1fr; }
            .card { padding: 1.5rem; }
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
            <a href="<%= ctx %>/">Home</a>
            <a href="<%= ctx %>/animes">Animes</a>
            <a href="<%= ctx %>/animes/new">Add Anime</a>
            <a class="active" href="<%= ctx %>/about">About</a>
        </nav>
    </div>
</header>

<main class="container">
    <section class="card">
        <h1>About AnimeLab</h1>
        <p class="lead">A lightweight Spring MVC web application for managing anime records with clean JSP views, Hibernate ORM persistence, and Jakarta Validation.</p>

        <div class="stack-grid">
            <div class="stack-item">
                <strong>Spring Framework 7</strong>
                <span>Annotation-based MVC routing, flash attributes, and <code>@InitBinder</code> field allowlisting.</span>
            </div>
            <div class="stack-item">
                <strong>Hibernate ORM &amp; JPA</strong>
                <span>Entity mapping with database-generated IDs and managed lifecycle operations.</span>
            </div>
            <div class="stack-item">
                <strong>Jakarta Validation</strong>
                <span>Server-side <code>@NotBlank</code> and <code>@Email</code> validation backed by Hibernate Validator.</span>
            </div>
            <div class="stack-item">
                <strong>Responsive JSP Views</strong>
                <span>Self-contained modern CSS views ready to serve from <code>/WEB-INF/views/</code> on Tomcat 11.</span>
            </div>
        </div>

        <a class="btn" href="<%= ctx %>/animes">Go to Anime List</a>
    </section>
</main>

<footer>
    AnimeLab &bull; Spring Framework 7
</footer>
</body>
</html>
