<%@ page import="java.util.Map" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.LinkedHashMap" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.YearMonth" %>
<html>
<head>
    <title>Histogramme</title>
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

        .chart-container {
            width: 80%;
            margin: 0 auto;
            padding: 20px;
            background: #f9f9f9;
            border-radius: 12px;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>

<div class="sidebar">
    <h2>🍴 RestoApp</h2>
    <ul>
        <li><a href="menus" ><i class="fas fa-utensils"></i> Menu</a></li>
        <li><a href="tables" ><i class="fas fa-chair"></i> Tables</a></li>
        <li><a href="liste-commandes" ><i class="fas fa-receipt"></i> Commandes</a></li>
        <li><a href="reserver" ><i class="fas fa-calendar-check"></i> Réservations</a></li>
        <li><a href="histogramme" ><i class="fas fa-chart-bar"></i> Histogramme</a></li>
        <li><a href="statistiques" ><i class="fas fa-star"></i> Top 10 Plats</a></li>
    </ul>
</div>

<div class="content">
    <div class="table-container">
    <h2>Histogramme des Recettes (6 derniers mois)</h2>

    <div class="chart-container">
        <canvas id="recetteChart" width="600" height="300"></canvas>
    </div>
    </div>
</div>

<%
    Map<String, Double> recettesParMois = (Map<String, Double>) request.getAttribute("recettesParMois");
%>

<script src="js/chart.min.js"></script>
<script>
    const ctx = document.getElementById('recetteChart').getContext('2d');

    const gradient = ctx.createLinearGradient(0, 0, 0, 400);
    gradient.addColorStop(0, 'rgba(54, 162, 235, 0.9)');
    gradient.addColorStop(1, 'rgba(54, 162, 235, 0.3)');

    const chart = new Chart(ctx, {
        type: 'bar',
        data: {
            <%
                 DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
                 DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", java.util.Locale.FRENCH);

                 java.util.List<String> moisFormates = recettesParMois.keySet().stream()
                     .map(m -> YearMonth.parse(m, inputFormatter).format(outputFormatter))
                     .collect(java.util.stream.Collectors.toList());
             %>

            labels: [<%= moisFormates.stream()
        .map(m -> "\"" + m + "\"")
        .collect(java.util.stream.Collectors.joining(",")) %>],
            datasets: [{
                label: 'Recette (Ar)',
                data: [<%= recettesParMois.values().stream()
                        .map(v -> String.format("%.2f", v))
                        .collect(java.util.stream.Collectors.joining(",")) %>],
                backgroundColor: gradient,
                borderColor: 'rgba(54, 162, 235, 1)',
                borderWidth: 1,
                borderRadius: 8,
                hoverBackgroundColor: 'rgba(255, 99, 132, 0.7)',
                hoverBorderColor: 'rgba(255, 99, 132, 1)'
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: {
                    labels: {
                        font: { size: 14 }
                    }
                },
                tooltip: {
                    backgroundColor: '#333',
                    titleColor: '#fff',
                    bodyColor: '#fff',
                    cornerRadius: 8
                }
            },
            scales: {
                y: {
                    beginAtZero: true,
                    title: {
                        display: true,
                        text: 'Montant (Ar)',
                        font: { size: 14, weight: 'bold' }
                    }
                },
                x: {
                    title: {
                        display: true,
                        text: 'Mois',
                        font: { size: 14, weight: 'bold' }
                    }
                }
            }
        }
    });
</script>

</body>
</html>
