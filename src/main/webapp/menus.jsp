<%@ page import="com.example.model.Menu" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des plats</title>
    <link rel="stylesheet" href="css/table.css">
    <link rel="stylesheet" href="assets/fontawesome/css/all.min.css">
    <style>
        body {
            display: flex;
            margin: 0;
            font-family: Arial, sans-serif;
            background-color: #f5f7fa;
            min-height: 100vh;
        }

        .sidebar {
            position: fixed;
            left: 0;
            top: 0;
            width: 220px;
            background-color: #1e1f29;
            color: #fff;
            padding: 20px;
            height: 100vh;
            overflow-y: auto;
        }

        .sidebar h2 {
            font-size: 18px;
            margin-bottom: 20px;
            color: #fff;
            text-align: center;
        }

        .sidebar ul {
            list-style: none;
            padding: 0;
        }

        .sidebar li {
            margin: 10px 0;
        }

        .sidebar a {
            color: white;
            text-decoration: none;
            display: block;
            padding: 10px;
            border-radius: 5px;
        }

        .sidebar a:hover {
            background-color: #555;
        }

        .content {
            flex: 1;
            margin-left: 220px;
            padding: 20px;
        }

    </style>
</head>
<body>

<div class="sidebar">
    <h2>🍴 RestoApp</h2>
    <ul>
        <li><a href="menus"><i class="fas fa-utensils"></i> Menu</a></li>
        <li><a href="tables"><i class="fas fa-chair"></i> Tables</a></li>
        <li><a href="liste-commandes"><i class="fas fa-receipt"></i> Commandes</a></li>
        <li><a href="reserver"><i class="fas fa-calendar-check"></i> Réservations</a></li>
        <li><a href="histogramme"><i class="fas fa-chart-bar"></i> Histogramme</a></li>
        <li><a href="statistiques"><i class="fas fa-star"></i> Top 10 Plats</a></li>
    </ul>
</div>

<div class="content">
    <div class="table-container">
        <h2>Liste des plats</h2>
    <br>
        <a href="ajouter-menu" class="btn btn-add">
            <i class="fas fa-plus"></i> Ajouter un plat
        </a>

        <form class="search-form" method="get" action="rechercher-menu">
            <input type="text" name="motCle" placeholder="Rechercher un plat..." />
            <button type="submit"><i class="fas fa-search"></i> Rechercher</button>
            <a href="menus" class="btn btn-edit">
                Tout afficher
            </a>
        </form>

        <br>

        <table class="table">
            <thead>
            <tr>
                <th>ID Plat</th>
                <th>Nom Plat</th>
                <th>Prix Unitaire</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<Menu> menus = (List<com.example.model.Menu>) request.getAttribute("menus");
                if (menus != null) {
                    for (com.example.model.Menu m : menus) {
            %>
            <tr>
                <td><%= m.getIdplat() %></td>
                <td><%= m.getNomplat() %></td>
                <td><%= m.getPu() %> Ar</td>
                <td>
                    <a href="modifier-menu?id=<%= m.getIdplat() %>" class="btn btn-edit" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </a>
                    <a href="supprimer-menu?id=<%= m.getIdplat() %>" class="btn btn-delete" title="Supprimer"
                       onclick="return confirm('Voulez-vous supprimer ce plat ?');">
                        <i class="fas fa-trash-alt"></i>
                    </a>
                </td>
            </tr>
            <%
                    }
                }
            %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
