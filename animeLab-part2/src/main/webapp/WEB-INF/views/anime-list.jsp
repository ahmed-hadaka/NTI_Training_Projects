<%@ page import="org.hadaka.model.Anime" %>
<%@ page import="java.util.List" %>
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
    String flashMessage = (String) request.getAttribute("message");
    List<Anime> animeList = (List<Anime>) request.getAttribute("animeList");
    int count = (animeList != null) ? animeList.size() : 0;
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Animes — AnimeLab</title>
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
            --success-bg: #f0fdf4;
            --success-border: #bbf7d0;
            --success-text: #166534;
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
            max-width: 1040px;
            width: 100%;
            margin: 0 auto;
            padding: 2.25rem 1.25rem;
            flex: 1;
        }

        .page-header {
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 1rem;
            flex-wrap: wrap;
            margin-bottom: 1.5rem;
        }

        .page-header h1 {
            font-size: 1.85rem;
            font-weight: 800;
            letter-spacing: -0.02em;
        }

        .subtitle {
            color: var(--muted);
            font-size: 0.95rem;
        }

        .alert-success {
            background: var(--success-bg);
            border: 1px solid var(--success-border);
            color: var(--success-text);
            border-radius: 10px;
            padding: 0.85rem 1.1rem;
            margin-bottom: 1.25rem;
            font-size: 0.93rem;
            font-weight: 500;
        }

        .card {
            background: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            box-shadow: var(--shadow);
            overflow: hidden;
        }

        .table-wrap {
            width: 100%;
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            text-align: left;
            font-size: 0.94rem;
        }

        thead th {
            background: #f8fafc;
            color: var(--muted);
            font-weight: 600;
            font-size: 0.8rem;
            text-transform: uppercase;
            letter-spacing: 0.04em;
            padding: 0.85rem 1.25rem;
            border-bottom: 1px solid var(--border);
        }

        tbody td {
            padding: 1rem 1.25rem;
            border-bottom: 1px solid var(--border);
            vertical-align: middle;
        }

        tbody tr:last-child td { border-bottom: none; }

        tbody tr:hover { background: #f8fafc; }

        .id-pill {
            display: inline-block;
            background: #f1f5f9;
            color: var(--muted);
            font-weight: 600;
            font-size: 0.8rem;
            padding: 0.2rem 0.55rem;
            border-radius: 6px;
        }

        .anime-name {
            font-weight: 600;
            color: var(--text);
            text-decoration: none;
        }

        .anime-name:hover { color: var(--primary); }

        .row-actions {
            display: flex;
            align-items: center;
            justify-content: flex-end;
            gap: 0.5rem;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 0.62rem 1.15rem;
            border-radius: 9px;
            font-size: 0.9rem;
            font-weight: 600;
            text-decoration: none;
            border: 1px solid transparent;
            cursor: pointer;
            transition: background 0.15s, border-color 0.15s, color 0.15s;
        }

        .btn-primary {
            background: var(--primary);
            color: #ffffff;
        }

        .btn-primary:hover { background: var(--primary-hover); }

        .btn-sm {
            padding: 0.4rem 0.75rem;
            font-size: 0.83rem;
            border-radius: 7px;
        }

        .btn-ghost {
            background: #ffffff;
            border-color: var(--border);
            color: var(--text);
        }

        .btn-ghost:hover { background: #f1f5f9; }

        .btn-danger-ghost {
            background: #ffffff;
            border-color: #fecaca;
            color: var(--danger);
        }

        .btn-danger-ghost:hover { background: var(--danger-bg); }

        .empty {
            text-align: center;
            padding: 3.5rem 1.5rem;
        }

        .empty h2 {
            font-size: 1.2rem;
            margin-bottom: 0.4rem;
        }

        .empty p {
            color: var(--muted);
            font-size: 0.95rem;
            margin-bottom: 1.25rem;
        }

        footer {
            text-align: center;
            color: var(--muted);
            font-size: 0.85rem;
            padding: 1.5rem 1rem;
        }

        @media (max-width: 640px) {
            thead { display: none; }
            tbody, tr, td { display: block; width: 100%; }
            tbody tr {
                padding: 1rem 1.15rem;
                border-bottom: 1px solid var(--border);
            }
            tbody td {
                border: none;
                padding: 0.25rem 0;
            }
            tbody td[data-label]::before {
                content: attr(data-label) ": ";
                font-weight: 600;
                color: var(--muted);
                font-size: 0.82rem;
                margin-right: 0.35rem;
            }
            .row-actions {
                justify-content: flex-start;
                margin-top: 0.6rem;
            }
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
    <div class="page-header">
        <div>
            <h1>Anime List</h1>
            <p class="subtitle"><%= count %> <%= count == 1 ? "entry" : "entries" %> in your catalog</p>
        </div>
        <a class="btn btn-primary" href="<%= ctx %>/animes/new">+ Add Anime</a>
    </div>

    <% if (flashMessage != null && !flashMessage.isBlank()) { %>
        <div class="alert-success" role="status"><%= esc(flashMessage) %></div>
    <% } %>

    <section class="card">
        <% if (animeList != null && !animeList.isEmpty()) { %>
            <div class="table-wrap">
                <table>
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th style="text-align: right;">Actions</th>
                    </tr>
                    </thead>
                    <tbody>
                    <% for (Anime anime : animeList) { %>
                        <tr>
                            <td data-label="ID"><span class="id-pill">#<%= esc(anime.getId()) %></span></td>
                            <td data-label="Name">
                                <a class="anime-name" href="<%= ctx %>/anime/<%= anime.getId() %>"><%= esc(anime.getName()) %></a>
                            </td>
                            <td data-label="Email"><%= esc(anime.getEmail()) %></td>
                            <td>
                                <div class="row-actions">
                                    <a class="btn btn-sm btn-ghost" href="<%= ctx %>/anime/<%= anime.getId() %>">View</a>
                                    <button type="button"
                                            class="btn btn-sm btn-danger-ghost"
                                            data-id="<%= anime.getId() %>"
                                            data-name="<%= esc(anime.getName()) %>"
                                            onclick="deleteAnime(this)">Delete</button>
                                </div>
                            </td>
                        </tr>
                    <% } %>
                    </tbody>
                </table>
            </div>
        <% } else { %>
            <div class="empty">
                <h2>No animes yet</h2>
                <p>Add your first anime to see it listed here.</p>
                <a class="btn btn-primary" href="<%= ctx %>/animes/new">+ Create First Anime</a>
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
                window.location.reload();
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
