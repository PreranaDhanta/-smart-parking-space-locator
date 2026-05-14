# Smart Parking Space Locator — Hardware Diagram & Requirements (Report Assets)

## Hardware Requirements (Recommended)
- **CPU:** Quad-core Intel i5 / AMD Ryzen 5 (2.5 GHz or higher)
- **RAM:** 16 GB
- **Storage:** 50 GB free SSD (for Maven dependencies + build + database growth)
- **Network:** 10/100 Mbps (not mandatory if running locally; required for Swagger/UI access via browser if remote)
- **Display:** 1366×768 minimum (for web UI testing)

## Deployment Assumptions
- **Development/Testing:** Local run with **H2** (in-memory) or local **MySQL**
- **Production Option:** **MySQL 8.0+** as persistent storage

## Diagram (Mermaid) — Hardware/Deployment View

> Copy this Mermaid block into any Mermaid renderer (e.g., mermaid.live) or paste into docs that support Mermaid.

```mermaid
flowchart LR
  U[User / Admin]
  B[Web Browser / API Client]

  subgraph ClientSide[Client Side]
    B
  end

  subgraph AppServer[Application Server]
    S[Spring Boot App]
    C1[ParkingController]
    C2[WebController]
    SV[ParkingService]
    JPA[JPA Repositories]
  end

  subgraph DataStore[Database]
    DB[(H2 / MySQL Tables
parking_spots
vehicles
tickets
users)]
  end

  U -->|HTTP| B
  B -->|HTTP/REST| C1
  B -->|HTTP (HTML)| C2

  C1 --> SV
  C2 --> SV

  SV --> JPA
  JPA --> DB
```

## Diagram (ASCII Preview)

```
+------------------+        +------------------------------+
| User / Admin     |        | Application Server          |
| Web Browser/API  | -----> | Spring Boot (Controllers + |
| Client           |        | Service + JPA)              |
+------------------+        +------------------------------+
                                   |
                                   | JPA (DB access)
                                   v
                         +------------------------------+
                         | Database                    |
                         | (H2 for testing / MySQL)   |
                         | parking_spots               |
                         | vehicles                    |
                         | tickets                     |
                         | users                       |
                         +------------------------------+
```

