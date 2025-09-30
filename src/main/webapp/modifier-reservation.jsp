<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.model.Reserver" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="com.example.model.Table" %>
<%@ page import="java.util.List" %>
<%
    Reserver r = (Reserver) request.getAttribute("reservation");
    String datetimeValue = "";
    if (r != null && r.getDateReserv() != null) {
        datetimeValue = r.getDateReserv().toLocalDateTime().toString();
    }
%>
<html>
<head>
    <title>Modifier une Réservation</title>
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
    <form action="modifier-reservation" method="post" class="form">
        <h2>Modifier une réservation</h2>
        <input type="hidden" name="idreserv" value="<%= r.getIdreserv() %>" />

        <label>Choisir une table :</label>
        <select name="idtable" required>
            <%
                List<Table> tables = (List<Table>) request.getAttribute("tablesLibres");
                String idTableActuelle = r.getIdtable();

                if (tables != null && !tables.isEmpty()) {
                    for (Table t : tables) {
                        boolean selected = t.getIdtable().equals(idTableActuelle);
            %>
            <option value="<%= t.getIdtable() %>" <%= selected ? "selected" : "" %>>
                <%= t.getDesignation() %>
            </option>
            <%
                }
            } else {
            %>
            <option disabled>Aucune table disponible</option>
            <%
                }
            %>
        </select><br>

        <label>Date de réservation:</label>
        <input type="date" name="date_de_reserv" value="<%= r.getDateDeReserv() %>" required><br>

        <label>Date & Heure:</label>
        <input type="datetime-local" name="date_reserv"
               value="<%= datetimeValue.replace(" ", "T") %>" required><br>

        <label>Nom client:</label>
        <input type="text" name="nomcli" value="<%= r.getNomcli() %>" required><br><br>

        <input type="submit" value="Modifier">
    </form>
</div>
</body>
</html>
