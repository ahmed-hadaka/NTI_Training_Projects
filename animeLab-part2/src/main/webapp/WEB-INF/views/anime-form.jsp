<%@ page import="org.hadaka.model.Anime" %>
<%@ page import="org.springframework.validation.BindingResult" %>
<%@ page import="org.springframework.validation.ObjectError" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%!
    private String esc(Object value) {
        if (value == null) return "";
        return value.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>
<%
    String ctx = request.getContextPath();
    Anime anime = (Anime) request.getAttribute("anime");
    String nameVal = (anime != null && anime.getName() != null) ? anime.getName() : "";
    String emailVal = (anime != null && anime.getEmail() != null) ? anime.getEmail() : "";

    BindingResult result = (BindingResult)
            request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "anime");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Anime — AnimeLab</title>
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
            --danger-bg: #fef2f2;
            --danger-border: #fecaca;
            --danger-text: #991b1b;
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
            max-width: 560px;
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
            font-size: 1.7rem;
            font-weight: 800;
            letter-spacing: -0.02em;
            margin-bottom: 0.35rem;
        }

        .subtitle {
            color: var(--muted);
            font-size: 0.95rem;
            margin-bottom: 1.75rem;
        }

        .alert-error {
            background: var(--danger-bg);
            border: 1px solid var(--danger-border);
            color: var(--danger-text);
            border-radius: 10px;
            padding: 0.85rem 1.1rem;
            margin-bottom: 1.25rem;
            font-size: 0.92rem;
        }

        .alert-error ul {
            margin-left: 1.15rem;
            margin-top: 0.25rem;
        }

        .form-group {
            margin-bottom: 1.25rem;
        }

        label {
            display: block;
            font-size: 0.9rem;
            font-weight: 600;
            margin-bottom: 0.4rem;
            color: var(--text);
        }

        input[type="text"],
        input[type="email"] {
            width: 100%;
            padding: 0.72rem 0.95rem;
            font-size: 0.96rem;
            font-family: inherit;
            color: var(--text);
            background: #ffffff;
            border: 1px solid #cbd5e1;
            border-radius: 9px;
            transition: border-color 0.15s, box-shadow 0.15s;
        }

        input:focus {
            outline: none;
            border-color: var(--primary);
            box-shadow: 0 0 0 3px rgba(79, 70, 229, 0.15);
        }

        .hint {
            display: block;
            font-size: 0.8rem;
            color: var(--muted);
            margin-top: 0.3rem;
        }

        .actions {
            display: flex;
            gap: 0.75rem;
            margin-top: 1.75rem;
            flex-wrap: wrap;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 0.7rem 1.3rem;
            border-radius: 9px;
            font-size: 0.94rem;
            font-weight: 600;
            text-decoration: none;
            border: 1px solid transparent;
            cursor: pointer;
            transition: background 0.15s, border-color 0.15s;
        }

        .btn-primary {
            background: var(--primary);
            color: #ffffff;
            flex: 1;
        }

        .btn-primary:hover { background: var(--primary-hover); }

        .btn-secondary {
            background: #ffffff;
            border-color: var(--border);
            color: var(--text);
        }

        .btn-secondary:hover { background: #f1f5f9; }

        footer {
            text-align: center;
            color: var(--muted);
            font-size: 0.85rem;
            padding: 1.5rem 1rem;
        }

        @media (max-width: 640px) {
            .card { padding: 1.5rem; }
            .actions .btn { width: 100%; flex: none; }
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
            <a class="active" href="<%= ctx %>/animes/new">Add Anime</a>
            <a href="<%= ctx %>/about">About</a>
        </nav>
    </div>
</header>

<main class="container">
    <section class="card">
        <h1>Create New Anime</h1>
        <p class="subtitle">The record ID is generated automatically when saved.</p>

        <% if (result != null && result.hasErrors()) { %>
            <div class="alert-error" role="alert">
                <strong>Please fix the following errors:</strong>
                <ul>
                    <% for (ObjectError err : result.getAllErrors()) { %>
                        <li><%= esc(err.getDefaultMessage()) %></li>
                    <% } %>
                </ul>
            </div>
        <% } %>

        <form action="<%= ctx %>/animes/create" method="post" >
            <div class="form-group">
                <label for="name">Name</label>
                <input id="name"
                       type="text"
                       name="name"
                       value="<%= esc(nameVal) %>"
                       placeholder="e.g. Fullmetal Alchemist"
                       required>
            </div>

            <div class="form-group">
                <label for="email">Email</label>
                <input id="email"
                       type="email"
                       name="email"
                       value="<%= esc(emailVal) %>"
                       placeholder="contact@example.com"
                       required>
                <span class="hint">Must be a valid email address.</span>
            </div>

            <div class="actions">
                <button type="submit" class="btn btn-primary">Create Anime</button>
                <a href="<%= ctx %>/animes" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </section>
</main>

<footer>
    AnimeLab &bull; Spring Framework 7
</footer>
</body>
</html>
