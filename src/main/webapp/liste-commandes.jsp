<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.model.Commande" %>
<%@ page import="com.example.model.LigneCommande" %>
<%@ page import="java.text.SimpleDateFormat" %>
<html>
<head>
    <title>Liste des Commandes</title>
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
        <h2>Liste des Commandes</h2>
        <br>
        <a href="ajouter-commande" class="btn btn-add">
            <i class="fas fa-plus"></i> Nouvelle commande
        </a>
        <br><br>

        <!-- Formulaire de recherche -->
        <form method="post" action="rechercher-commande" class="filter-form">
            <div class="form-row">
                <label for="filtre">Filtrer par :</label>
                <select name="filtre" id="filtre" onchange="afficherChamps()">
                    <option value="nom">Nom du client</option>
                    <option value="dateUnique">Date unique</option>
                    <option value="entreDates">Intervalle de dates</option>
                </select>


            <div id="champNom" class="champ-filtre">
                <label for="nomcli">Nom du client :</label>
                <input type="text" name="nomcli" placeholder="Nom client">
            </div>

            <div id="champDateUnique" class="champ-filtre" style="display: none;">
                <label for="dateUnique">Date :</label>
                <input type="date" name="dateUnique">
            </div>

            <div id="champDates" class="champ-filtre" style="display: none;">
                <label>Du :</label>
                <input type="date" name="dateDebut" placeholder="Date début">
                <label>Au :</label>
                <input type="date" name="dateFin" placeholder="Date fin">
            </div>

            <button type="submit"><i class="fas fa-search"></i> Rechercher</button>
        <a href="liste-commandes" class="btn btn-edit">Tout afficher</a>
            </div>
    </form>

        <%
            List<Commande> commandes = (List<Commande>) request.getAttribute("commandes");
            Double recetteTotale = (Double) request.getAttribute("recetteTotale");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        %>

        <% if (commandes != null && !commandes.isEmpty()) { %>
        <div class="filter-form">
        <h3 style="color: #2c3e50"><strong>Recette totale :</strong> <%= String.format("%.2f", recetteTotale != null ? recetteTotale : 0.0) %> Ar</h3><br>
        </div>

        <table class="table">
            <thead>
            <tr>
                <th>ID Commande</th>
                <th>Nom Client</th>
                <th>Type</th>
                <th>Nom de la Table</th>
                <th>Date</th>
                <th>Nom du Plat</th>
                <th>Quantité</th>
                <th>Prix Unitaire</th>
                <th>Prix Total Commande</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <% for (Commande c : commandes) {
                List<LigneCommande> lignes = c.getLignes();
                double totalCommande = 0;
                if (lignes != null && !lignes.isEmpty()) {
                    for (LigneCommande l : lignes) {
                        totalCommande += l.getPu() * l.getQuantite();
                    }

                    for (int i = 0; i < lignes.size(); i++) {
                        LigneCommande ligne = lignes.get(i);
            %>
            <tr>
                <% if (i == 0) { %>
                <td rowspan="<%= lignes.size() %>"><%= c.getIdcom() %></td>
                <td rowspan="<%= lignes.size() %>"><%= c.getNomcli() %></td>
                <td rowspan="<%= lignes.size() %>"><%= c.getTypecom() %></td>
                <td rowspan="<%= lignes.size() %>"><%= (c.getNomTable() == null || c.getNomTable().isEmpty()) ? "-" : c.getNomTable() %></td>
                <td rowspan="<%= lignes.size() %>"><%= sdf.format(c.getDatecom()) %></td>
                <% } %>
                <td><%= ligne.getNomplat() %></td>
                <td><%= ligne.getQuantite() %></td>
                <td><%= String.format("%.2f", (double) ligne.getPu()) %> Ar</td>
                <% if (i == 0) { %>
                <td rowspan="<%= lignes.size() %>"><%= String.format("%.2f", totalCommande) %> Ar</td>
                <td rowspan="<%= lignes.size() %>">
                    <a href="modifier-commande?idcom=<%= c.getIdcom() %>" class="btn btn-edit" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </a>
                    <a href="supprimer-commande?idcom=<%= c.getIdcom() %>" class="btn btn-delete" onclick="return confirm('Voulez-vous supprimer cette commande ?');" title="Supprimer">
                        <i class="fas fa-trash"></i>
                    </a>
                    <% if (!c.isEtat()) { %>
                    <form action="payer-addition" method="post">
                        <input type="hidden" name="idcom" value="<%= c.getIdcom() %>">
                        <input type="hidden" name="idtable" value="<%= c.getIdtable() %>">
                        <input type="hidden" name="typecom" value="<%= c.getTypecom() %>">
                        <button type="submit" class="btn btn-add">Payer l'addition</button>
                    </form>
                    <% } else { %>
                    <a href="facture-pdf?idcom=<%= c.getIdcom() %>" target="_blank" class="btn btn-add">
                        PDF Facture
                    </a>
                    <% } %>
                </td>
                <% } %>
            </tr>
            <%     }
            } else { %>
            <tr>
                <td><%= c.getIdcom() %></td>
                <td><%= c.getNomcli() %></td>
                <td><%= c.getTypecom() %></td>
                <td><%= (c.getNomTable() == null || c.getNomTable().isEmpty()) ? "-" : c.getNomTable() %></td>
                <td><%= sdf.format(c.getDatecom()) %></td>
                <td colspan="3">Aucun plat</td>
                <td>0.00 Ar</td>
                <td>
                    <a href="modifier-commande?idcom=<%= c.getIdcom() %>" class="btn btn-edit" title="Modifier">
                        <i class="fas fa-edit"></i>
                    </a>
                    <a href="supprimer-commande?idcom=<%= c.getIdcom() %>" class="btn btn-delete" onclick="return confirm('Voulez-vous supprimer cette commande ?');" title="Supprimer">
                        <i class="fas fa-trash"></i>
                    </a>
                    <a href="facture-pdf?idcom=<%= c.getIdcom() %>" target="_blank" class="btn btn-add">
                        PDF Facture
                    </a>
                </td>
            </tr>
            <%   }
            } %>
            </tbody>
        </table>
        <% } else { %>
        <h3>Aucune commande trouvée.</h3>
        <% } %>
    </div>

</div>


<script>
    function afficherChamps() {
        const filtre = document.getElementById("filtre").value;

        document.getElementById("champNom").style.display = "none";
        document.getElementById("champDateUnique").style.display = "none";
        document.getElementById("champDates").style.display = "none";


        if (filtre === "nom") {
            document.getElementById("champNom").style.display = "inline";
        } else if (filtre === "dateUnique") {
            document.getElementById("champDateUnique").style.display = "inline";
        } else if (filtre === "entreDates") {
            document.getElementById("champDates").style.display = "inline";
        }

        window.onload = afficherChamps;
    }

</script>

</body>
</html>
