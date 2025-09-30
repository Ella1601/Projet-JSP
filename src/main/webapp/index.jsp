<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>

    <!-- Fonts et CSS -->
    <link rel="stylesheet" href="css/table.css">
    <link rel="stylesheet" href="assets/fontawesome/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">

    <script src="js/jquery-3.6.0.min.js"></script>

    <!-- Styles internes -->
    <style>
        body {
            margin: 0;
            font-family: 'Inter', Arial, sans-serif;
            background: linear-gradient(135deg, #f0f0f0, #e6e6e6);
            min-height: 100vh;
            overflow: hidden;
        }

        /* Arrière-plan avec formes grises */
        .background-shapes::before,
        .background-shapes::after {
            content: '';
            position: absolute;
            border-radius: 50%;
            background: rgba(150, 150, 150, 0.1);
            z-index: 0;
        }

        .background-shapes::before {
            width: 300px;
            height: 300px;
            top: -80px;
            left: -80px;
        }

        .background-shapes::after {
            width: 400px;
            height: 400px;
            bottom: -120px;
            right: -100px;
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
            z-index: 2;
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
            transition: background-color 0.3s;
        }

        .sidebar a:hover {
            background-color: #555;
        }

        .main {
            margin-left: 220px;
            display: flex;
            align-items: center;
            justify-content: center;
            height: 100vh;
            position: relative;
            z-index: 1;
        }

        .welcome {
            text-align: center;
            animation: fadeInUp 1.5s ease-out;
            z-index: 2;
        }

        .welcome h1 {
            font-size: 3em;
            color: #333;
            margin-bottom: 0.5em;
        }

        .welcome p {
            font-size: 1.5em;
            color: #666;
            max-width: 800px;
        }

        @keyframes fadeInUp {
            0% {
                opacity: 0;
                transform: translateY(30px);
            }
            100% {
                opacity: 1;
                transform: translateY(0);
            }
        }
    </style>
</head>
<body>

<!-- Arrière-plan avec formes -->
<div class="background-shapes"></div>

<!-- Sidebar -->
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

<!-- Main content -->
<div class="main">
    <div class="welcome">
        <h1>Bienvenue sur RestoApp <i class="fas fa-utensils"></i></h1>
        <p>Votre tableau de bord pour gérer les menus, réservations, commandes et plus encore. Explorez les fonctionnalités à gauche !</p>
    </div>
</div>

</body>
</html>
