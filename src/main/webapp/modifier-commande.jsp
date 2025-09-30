<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.model.Commande" %>
<%@ page import="com.example.model.LigneCommande" %>
<%@ page import="com.example.model.Menu" %>
<%@ page import="com.example.model.Table" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>

<html>
<head>
    <title>Modifier une Commande</title>
    <link rel="stylesheet" href="css/form.css">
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
    <script>
        function toggleTableField() {
            var type = document.getElementById("typecom").value;
            document.getElementById("tableField").style.display = type === "commande sur table" ? "block" : "none";
        }

        window.onload = toggleTableField;
    </script>
</head>
<body>
<%
    Commande commande = (Commande) request.getAttribute("commande");
    List<LigneCommande> lignes = (List<LigneCommande>) request.getAttribute("lignes");
    List<Menu> menus = (List<Menu>) request.getAttribute("menus");
    List<Table> tables = (List<Table>) request.getAttribute("tables");

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
%>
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
    <form action="modifier-commande" method="post" class="form">
        <h2>Modifier un commande</h2>
        <input type="hidden" name="idcom" value="<%= commande.getIdcom() %>">

        <label>Nom Client:</label>
        <input type="text" name="nomcli" value="<%= commande.getNomcli() %>" required><br><br>

        <label>Type de Commande:</label>
        <select name="typecom" id="typecom" onchange="toggleTableField()" required>
            <option value="a emporter" <%= commande.getTypecom().equals("a emporter") ? "selected" : "" %>>À emporter</option>
            <option value="commande sur table" <%= commande.getTypecom().equals("commande sur table") ? "selected" : "" %>>Commande sur table</option>
        </select><br><br>

        <div id="tableField" style="display:none;">
            <label>Choisir une table :</label>
            <select name="idtable">
                <option value="">-- Aucune --</option>
                <% for (Table t : tables) { %>
                <option value="<%= t.getIdtable() %>" <%= t.getIdtable().equals(commande.getIdtable()) ? "selected" : "" %>>
                    <%= t.getDesignation() %>
                </option>
                <% } %>
            </select><br><br>
        </div>

        <label>Date:</label>
        <input type="date" name="datecom" value="<%= sdf.format(commande.getDatecom()) %>" required><br><br>

        <label>Plats et Quantités:</label><br>
        <%
            if (menus != null && !menus.isEmpty()) {
                for (int i = 0; i < menus.size(); i++) {
                    Menu m = menus.get(i);
                    LigneCommande ligneTrouvee = null;
                    if (lignes != null) {
                        for (LigneCommande l : lignes) {
                            if (l.getIdplat().equals(m.getIdplat())) {
                                ligneTrouvee = l;
                                break;
                            }
                        }
                    }

                    boolean checked = ligneTrouvee != null;
                    int quantite = (ligneTrouvee != null) ? ligneTrouvee.getQuantite() : 1;
                    double prixTotal = checked ? m.getPu() * quantite : 0.00;
        %>
        <div class="plat-ligne">
            <input type="checkbox" name="idplat" value="<%= m.getIdplat() %>" id="plat_<%= i %>"
                <%= checked ? "checked" : "" %> onchange="calculerPrix(<%= i %>)">
            <label for="plat_<%= i %>"><%= m.getNomplat() %> ( <%= m.getPu() %> Ar )</label>
            Quantité:
            <input type="number" name="quantite_<%= m.getIdplat() %>" min="1"
                   value="<%= quantite %>" id="quantite_<%= i %>" style="width: 50px;" onchange="calculerPrix(<%= i %>)">
            <span class="prix-total">Prix total:
                <span id="prix_total_<%= i %>"><%= String.format("%.2f", prixTotal) %></span> Ar
            </span>
            <input type="hidden" id="prix_unitaire_<%= i %>" value="<%= m.getPu() %>">
        </div>
        <%
            }
        } else {
        %>
        <p style="color: red;">Aucun plat disponible.</p>
        <%
            }
        %>

        <br>
        <div style="margin-top: 20px; font-weight: bold; color: #2c3e50;">
            Prix total : <span id="prix_total_general">0.00</span> Ar
        </div>
        <br>
        <input type="submit" value="Modifier la commande">
    </form>
</div>
    <script>
        function toggleTableField() {
            var type = document.getElementById("typecom").value;
            document.getElementById("tableField").style.display = type === "commande sur table" ? "block" : "none";
        }

        function calculerPrix(index) {
            var checkbox = document.getElementById("plat_" + index);
            var quantiteInput = document.getElementById("quantite_" + index);
            var prixUnitaire = parseFloat(document.getElementById("prix_unitaire_" + index).value);
            var prixTotalSpan = document.getElementById("prix_total_" + index);

            if (checkbox.checked) {
                var quantite = parseInt(quantiteInput.value) || 0;
                var total = (quantite * prixUnitaire).toFixed(2);
                prixTotalSpan.textContent = total;
            } else {
                prixTotalSpan.textContent = "0.00";
            }

            calculerPrixTotalGeneral(); // Appelle la fonction de totalisation globale
        }

        function calculerPrixTotalGeneral() {
            var totalGeneral = 0;
            var menuCount = <%= menus != null ? menus.size() : 0 %>;

            for (let i = 0; i < menuCount; i++) {
                let checkbox = document.getElementById("plat_" + i);
                let quantiteInput = document.getElementById("quantite_" + i);
                let prixUnitaire = parseFloat(document.getElementById("prix_unitaire_" + i).value);

                if (checkbox.checked) {
                    let quantite = parseInt(quantiteInput.value) || 0;
                    totalGeneral += quantite * prixUnitaire;
                }
            }

            document.getElementById("prix_total_general").textContent = totalGeneral.toFixed(2);
        }

        window.onload = function() {
            toggleTableField();
            calculerPrixTotalGeneral();
        };
    </script>

</body>
</html>
