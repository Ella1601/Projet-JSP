<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.model.Menu" %>
<%@ page import="com.example.model.Table" %>
<html>
<head>
    <title>Nouvelle Commande</title>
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
</head>
<body>
    <%
    String nomCliParam = request.getParameter("nomcli");
    String idTableParam = request.getParameter("idtable");
    boolean viaReservation = nomCliParam != null && idTableParam != null;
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
        <form action="ajouter-commande" method="post" class="form">
            <h2>Ajouter une nouvelle commande</h2>
                <label>ID Commande:</label>
                <input type="text" name="idcom" required><br><br>

            <%
                String idReserv = request.getParameter("idreserv");
                if (idReserv != null) {
            %>
            <input type="hidden" name="idreserv" value="<%= idReserv %>">
            <%
                }
            %>

            <% if (viaReservation) { %>
                <label>Nom Client:</label>
                <input type="text" name="nomcli" value="<%= nomCliParam %>" readonly><br><br>
                <% } else { %>
                <label>Nom Client:</label>
                <input type="text" name="nomcli" required><br><br>
                <% } %>

            <label>Type de Commande:</label>
            <select name="typecom" id="typecom" onchange="toggleTableField()" required <%= viaReservation ? "disabled" : "" %>>
                <option value="a emporter" <%= !viaReservation ? "selected" : "" %>>À emporter</option>
                <option value="commande sur table" <%= viaReservation ? "selected" : "" %>>Commande sur table</option>
            </select>
            <br><br>

            <%-- Si le champ est désactivé, son nom ne sera pas envoyé dans la requête POST.
                 Donc, il faut le dupliquer avec un champ caché pour qu’il soit bien envoyé. --%>
            <% if (viaReservation) { %>
            <input type="hidden" name="typecom" value="commande sur table">
            <% } %>


            <div id="tableField" style="<%= viaReservation ? "display:block;" : "display:none;" %>">
                    <label>Choisir une table :</label>
                    <% if (viaReservation) { %>
                    <input type="text" name="idtable" value="<%= idTableParam %>" readonly><br><br>
                    <% } else { %>
                    <select name="idtable" id="idtable">
                        <option value="">-- Sélectionner une table --</option>
                        <%
                            List<Table> tables = (List<Table>) request.getAttribute("tables");
                            boolean hasLibre = false;
                            if (tables != null && !tables.isEmpty()) {
                                for (Table t : tables) {
                                    if (!t.isOccupation()) {
                                        hasLibre = true;
                        %>
                        <option value="<%= t.getIdtable() %>"><%= t.getDesignation() %></option>
                        <%
                                    }
                                }
                            }
                            if (!hasLibre) {
                        %>
                        <option disabled>Aucune table disponible</option>
                        <%
                            }
                        %>
                    </select><br><br>
                    <% } %>
                </div>

            <label>Date de Commande</label>
            <input type="date" name="datecom" id="datecom" required><br><br>

            <label>Plats et Quantités:</label><br>
            <%
                List<Menu> menus = (List<Menu>) request.getAttribute("menus");
                if (menus != null && !menus.isEmpty()) {
                    for (int i = 0; i < menus.size(); i++) {
                        Menu m = menus.get(i);
            %>
            <div class="plat-ligne">
                <input type="checkbox" name="idplat" value="<%= m.getIdplat() %>" id="plat_<%= i %>" onchange="calculerPrix(<%= i %>)">
                <label for="plat_<%= i %>"><%= m.getNomplat() %> ( <%= m.getPu() %> Ar )</label>
                Quantité:
                <input type="number" name="quantite_<%= m.getIdplat() %>" min="1" value="1" id="quantite_<%= i %>" onchange="calculerPrix(<%= i %>)">
                <span class="prix-total">Prix total: <span id="prix_total_<%= i %>">0.00</span> Ar</span>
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
            <input type="submit" value="Enregistrer">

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

        window.addEventListener('DOMContentLoaded', () => {
            const today = new Date();
            const formattedDate = today.toISOString().split('T')[0]; // format: YYYY-MM-DD
            document.getElementById('datecom').value = formattedDate;
        });
    </script>
</body>
</html>
