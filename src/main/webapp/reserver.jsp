<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.model.Reserver" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<html>
<head>
    <title>Liste des Réservations</title>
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
        <h2>Liste des réservations</h2>
        <br>
        <a href="ajouter-reservation" class="btn btn-add">
            <i class="fas fa-plus"></i> Ajouter une réservation
        </a>

        <form method="post" action="liste-reservations" class="filter-form">
            <div class="form-row">
                <label for="filtre">Filtrer par :</label>
                <select name="filtre" id="filtre" onchange="changerFiltre()">
                    <option value="nom">Nom du client</option>
                    <option value="dateUnique">Date unique</option>
                    <option value="intervalle">Intervalle de dates</option>
                </select>


            <div id="champ-nom" class="champ-filtre">
                <label for="nomcli">Nom du client :</label>
                <input type="text" name="nomcli" id="nomcli" placeholder="Nom du client" />
            </div>

            <div id="champ-date" class="champ-filtre" style="display: none;">
                <label for="dateUnique">Date :</label>
                <input type="date" name="dateUnique" id="dateUnique" />
            </div>

            <div id="champ-intervalle" class="champ-filtre" style="display: none;">
                <label for="dateDebut">Du :</label>
                <input type="date" name="dateDebut" id="dateDebut" />
                <label for="dateFin">Au :</label>
                <input type="date" name="dateFin" id="dateFin" />
            </div>

            <button type="submit"><i class="fas fa-search"></i> Rechercher</button>
            <a href="reserver" class="btn btn-edit">Tout afficher</a></div>
        </form>

        <%
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat heureFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        %>

        <table class="table">
            <thead>
                <tr>
                    <th>ID Réservation</th>
                    <th>Nom de la Table</th>
                    <th>Réservée le</th>
                    <th>Date prévue</th>
                    <th>Client</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <%
                List<Reserver> reservers = (List<Reserver>) request.getAttribute("reservers");
                if (reservers != null) {
                    for (Reserver r : reservers) {
            %>
            <tbody>
                <tr>
                    <td><%= r.getIdreserv() %></td>
                    <td><%= r.getNomTable() %></td>
                    <td><%= sdf.format(r.getDateDeReserv()) %></td>
                    <td><%= heureFormat.format(r.getDateReserv()) %></td>
                    <td><%= r.getNomcli() %></td>
                    <td>
                        <a href="modifier-reservation?id=<%= r.getIdreserv() %>" class="btn btn-edit" title="Modifier">
                            <i class="fas fa-edit"></i>
                        </a>
                        <a href="supprimer-reservation?id=<%= r.getIdreserv() %>" class="btn btn-delete" onclick="return confirm('Voulez-vous supprimer cette réservation ?');" title="Supprimer">
                            <i class="fas fa-trash"></i>
                        </a>

                        <%
                            boolean commandeFaite = r.getIdcom() != null;
                        %>

                        <% if (!commandeFaite) { %>
                        <a href="ajouter-commande?idtable=<%= r.getIdtable() %>&nomcli=<%= r.getNomcli() %>&idreserv=<%= r.getIdreserv() %>">
                            <button class="btn btn-edit"><i class="fas fa-utensils"></i> Commander</button>
                        </a>
                        <% } else { %>
                        <button class="btn btn-commande-faite" disabled>Commande effectuée <i class="fas fa-check"></i> </button>
                        <% } %>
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
<script>
    function changerFiltre() {
        const filtre = document.getElementById("filtre").value;
        document.getElementById("champ-nom").style.display = (filtre === "nom") ? "block" : "none";
        document.getElementById("champ-date").style.display = (filtre === "dateUnique") ? "block" : "none";
        document.getElementById("champ-intervalle").style.display = (filtre === "intervalle") ? "block" : "none";
    }

    window.onload = changerFiltre;
</script>
</body>
</html>
