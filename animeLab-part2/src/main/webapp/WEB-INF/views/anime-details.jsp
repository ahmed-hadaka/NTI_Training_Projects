<%@ page import="org.hadaka.model.Anime" %>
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
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= (anime != null) ? esc(anime.getName()) + " — AnimeLab" : "Anime Details — AnimeLab" %></title>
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
            max-width: 720px;
            width: 100%;
            margin: 0 auto;
            padding: 2.5rem 1.25rem;
            flex: 1;
        }

        .back-link {
            display: inline-block;
            color: var(--muted);
            text-decoration: none;
            font-size: 0.9rem;
            font-weight: 500;
            margin-bottom: 1rem;
        }

        .back-link:hover { color: var(--primary); }

        .card {
            background: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            box-shadow: var(--shadow);
            padding: 2.25rem;
        }

        .card-header {
            display: flex;
            align-items: center;
            gap: 1rem;
            margin-bottom: 1.75rem;
            padding-bottom: 1.5rem;
            border-bottom: 1px solid var(--border);
        }

        .avatar {
            width: 52px;
            height: 52px;
            border-radius: 12px;
            background: var(--primary-soft);
            color: var(--primary);
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 1.35rem;
            font-weight: 800;
            flex-shrink: 0;
        }

        .card-header h1 {
            font-size: 1.6rem;
            font-weight: 800;
            letter-spacing: -0.02em;
            line-height: 1.2;
        }

        .id-pill {
            display: inline-block;
            margin-top: 0.25rem;
            background: #f1f5f9;
            color: var(--muted);
            font-size: 0.78rem;
            font-weight: 600;
            padding: 0.15rem 0.55rem;
            border-radius: 6px;
        }

        .details-grid {
            display: grid;
            gap: 1rem;
            margin-bottom: 2rem;
        }

        .detail-row {
            background: #f8fafc;
            border: 1px solid var(--border);
            border-radius: 10px;
            padding: 0.9rem 1.15rem;
        }

        .detail-label {
            display: block;
            font-size: 0.78rem;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 0.04em;
            color: var(--muted);
            margin-bottom: 0.2rem;
        }

        .detail-value {
            font-size: 1rem;
            font-weight: 500;
            color: var(--text);
            word-break: break-word;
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

        .btn-secondary {
            background: #ffffff;
            border-color: var(--border);
            color: var(--text);
        }

        .btn-secondary:hover { background: #f1f5f9; }

        .btn-danger {
            background: #ffffff;
            border-color: #fecaca;
            color: var(--danger);
        }

        .btn-danger:hover { background: var(--danger-bg); }

        .not-found {
            text-align: center;
            padding: 1.5rem 0;
        }

        .not-found h1 {
            font-size: 1.5rem;
            margin-bottom: 0.5rem;
        }

        .not-found p {
            color: var(--muted);
            margin-bottom: 1.25rem;
        }

        footer {
            text-align: center;
            color: var(--muted);
            font-size: 0.85rem;
            padding: 1.5rem 1rem;
        }

        @media (max-width: 640px) {
            .card { padding: 1.5rem; }
            .actions .btn { flex: 1; }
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
            <a class="active" href="<%= ctx %>/animes">Animes</a>
            <a href="<%= ctx %>/animes/new">Add Anime</a>
            <a href="<%= ctx %>/about">About</a>
        </nav>
    </div>
</header>

<main class="container">
    <a class="back-link" href="<%= ctx %>/animes">&larr; Back to Anime List</a>

    <section class="card">
        <% if (anime != null) {
            String initial = (anime.getName() != null && !anime.getName().isBlank())
                    ? anime.getName().trim().substring(0, 1).toUpperCase()
                    : "A";
        %>
            <div class="card-header">
                <div class="avatar"><%= esc(initial) %></div>
                <div>
                    <h1><%= esc(anime.getName()) %></h1>
                    <span class="id-pill">ID #<%= esc(anime.getId()) %></span>
                </div>
            </div>

            <div class="details-grid">
                <div class="detail-row">
                    <span class="detail-label">Name</span>
                    <div class="detail-value"><%= esc(anime.getName()) %></div>
                </div>
                <div class="detail-row">
                    <span class="detail-label">Email</span>
                    <div class="detail-value"><%= esc(anime.getEmail()) %></div>
                </div>
                <div class="detail-row">
                    <span class="detail-label">Record ID</span>
                    <div class="detail-value"><%= esc(anime.getId()) %></div>
                </div>
            </div>

            <div class="actions">
                <a class="btn btn-secondary" href="<%= ctx %>/animes">Back to List</a>
                <button type="button"
                        class="btn btn-danger"
                        data-id="<%= anime.getId() %>"
                        data-name="<%= esc(anime.getName()) %>"
                        onclick="deleteAnime(this)">Delete Anime</button>
            </div>
        <% } else { %>
            <div class="not-found">
                <h1>Anime not found</h1>
                <p>The requested anime record could not be loaded.</p>
                <a class="btn btn-secondary" href="<%= ctx %>/animes">Return to Anime List</a>
            </div>
        <% } %>
    </section>
</main>

<footer>
    AnimeLab &bull; Spring Framework 7
</footer>

<script>
    function deleteAnime(button) {
        const id = button.getAttribute('data-id');
        const name = button.getAttribute('data-name');
        if (!confirm('Delete "' + name + '" (ID ' + id + ')?')) return;

        button.disabled = true;
        fetch('<%= ctx %>/animes/' + encodeURIComponent(id), {
            method: 'DELETE'
        }).then(function (response) {
            if (response.redirected) {
                window.location.href = response.url;
            } else if (response.ok) {
                window.location.href = '<%= ctx %>/animes';
            } else {
                alert('Failed to delete anime.');
                button.disabled = false;
            }
        }).catch(function () {
            alert('Network error while deleting anime.');
            button.disabled = false;
        });
    }
</script>
</body>
</html>
