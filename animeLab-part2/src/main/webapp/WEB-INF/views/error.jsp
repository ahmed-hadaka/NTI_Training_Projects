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
    BindingResult result = (BindingResult)
            request.getAttribute(BindingResult.MODEL_KEY_PREFIX + "anime");
    String exceptionMsg = (String) request.getAttribute("message");
    boolean hasBindingErrors = (result != null && result.hasErrors());
    boolean hasExceptionMsg = (exceptionMsg != null && !exceptionMsg.isBlank());
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error — AnimeLab</title>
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
            --danger: #dc2626;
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

        .nav-links a:hover {
            background: var(--primary-soft);
            color: var(--primary);
        }

        .container {
            max-width: 620px;
            width: 100%;
            margin: 0 auto;
            padding: 3rem 1.25rem;
            flex: 1;
        }

        .card {
            background: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            box-shadow: var(--shadow);
            padding: 2.25rem;
        }

        .icon {
            width: 48px;
            height: 48px;
            border-radius: 12px;
            background: var(--danger-bg);
            color: var(--danger);
            border: 1px solid var(--danger-border);
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: 800;
            font-size: 1.35rem;
            margin-bottom: 1.25rem;
        }

        h1 {
            font-size: 1.65rem;
            font-weight: 800;
            letter-spacing: -0.02em;
            margin-bottom: 0.4rem;
        }

        .subtitle {
            color: var(--muted);
            font-size: 0.95rem;
            margin-bottom: 1.5rem;
        }

        .error-box {
            background: var(--danger-bg);
            border: 1px solid var(--danger-border);
            color: var(--danger-text);
            border-radius: 10px;
            padding: 1rem 1.2rem;
            margin-bottom: 1.5rem;
            font-size: 0.94rem;
        }

        .error-box ul {
            margin-left: 1.2rem;
        }

        .error-box li + li {
            margin-top: 0.35rem;
        }

        .actions {
            display: flex;
            gap: 0.75rem;
            flex-wrap: wrap;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 0.65rem 1.2rem;
            border-radius: 9px;
            font-size: 0.92rem;
            font-weight: 600;
            text-decoration: none;
            border: 1px solid transparent;
            cursor: pointer;
            transition: background 0.15s, border-color 0.15s;
        }

        .btn-primary {
            background: var(--primary);
            color: #ffffff;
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
            .actions .btn { width: 100%; }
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
            <a href="<%= ctx %>/about">About</a>
        </nav>
    </div>
</header>

<main class="container">
    <section class="card">
        <div class="icon">!</div>
        <h1>Something went wrong</h1>
        <p class="subtitle">Please review the details below and try again.</p>

        <div class="error-box" role="alert">
            <% if (hasBindingErrors) { %>
                <ul>
                    <% for (ObjectError err : result.getAllErrors()) { %>
                        <li><%= esc(err.getDefaultMessage()) %></li>
                    <% } %>
                </ul>
            <% } %>

            <% if (hasExceptionMsg) { %>
                <p style="<%= hasBindingErrors ? "margin-top: 0.75rem;" : "" %>"><%= esc(exceptionMsg) %></p>
            <% } %>

            <% if (!hasBindingErrors && !hasExceptionMsg) { %>
                <p>An unexpected error occurred while processing your request.</p>
            <% } %>
        </div>

        <div class="actions">
            <a class="btn btn-primary" href="<%= ctx %>/animes/new">Back to Form</a>
            <a class="btn btn-secondary" href="<%= ctx %>/animes">Go to Anime List</a>
        </div>
    </section>
</main>

<footer>
    AnimeLab &bull; Spring Framework 7
</footer>
</body>
</html>
