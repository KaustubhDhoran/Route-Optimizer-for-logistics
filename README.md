# Delivery Route Planner & Optimizer for Logistics

A Java application designed for supply chain and delivery fleet management to calculate the most efficient transit paths, estimate travel durations, and generate route reports using graph algorithms and a MySQL database backend[cite: 7, 8].

---

## 📌 Features

- **Optimal Route Planning:** Calculates the shortest and most time-efficient routes between logistics hubs and delivery waypoints[cite: 8].
- **Distance & Time Estimation:** Computes accurate total transit distances (km) and estimated travel times (minutes)[cite: 8].
- **Automated Route Reporting:** Generates timestamped transit logs displaying full waypoint breakdowns from source to destination[cite: 8].
- **Database Persistence:** Stores location coordinates, route graphs, and transit metrics via MySQL.

---

## 🛠️ Tech Stack

- **Language:** Java (JDK 8+ / Core Java)
- **Database:** MySQL
- **Database Driver:** `mysql-connector-j-9.2.0` (JDBC)
- **IDE:** IntelliJ IDEA / Eclipse

---

## 📂 Project Structure

```text
DeliveryRoutePlanner/
├── src/
│   ├── model/               # Location, Route, and Vehicle data models
│   ├── dao/                 # JDBC Database operations & queries
│   ├── service/             # Pathfinding & shortest-route calculation logic
│   └── main/                # Main application entry point & console interface
├── lib/
│   └── mysql-connector-j-9.2.0.jar  # MySQL JDBC Driver
├── DeliveryRoutePlanner.iml # IntelliJ IDEA module configuration
└── README.md                # Project documentation
