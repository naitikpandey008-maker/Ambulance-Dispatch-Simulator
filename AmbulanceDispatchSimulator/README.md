# Ambulance Dispatch Simulator

An intermediate-level educational simulation built with Java, Spring Boot, Spring Data JPA, embedded file-based H2, HTML, CSS, JavaScript, and Leaflet/OpenStreetMap.

> **Safety note:** This is a demo only. It is not connected to emergency services, real ambulances, real hospitals, or real GPS. Never use it for actual emergency dispatch.

## Features in this starter ZIP

- Dark navy responsive operations dashboard
- Dashboard statistics and recent emergency activity
- Emergency registration with Critical / High / Medium / Low priority
- Dispatch an available ambulance based on straight-line distance
- Select a simulated hospital with available beds
- Complete a dispatch, release the ambulance, and restore the simulated bed count
- Ambulance and hospital pages
- Leaflet map with demo markers around Bhilai/Durg
- Simulated marker movement for a busy unit on the tracking page
- Spring Data JPA entities and repositories
- H2 file database; no MySQL installation required
- H2 browser console

## Requirements

- JDK 25
- Maven 3.10.0 (or use the Maven wrapper if you add one)
- Internet connection for the Leaflet map tiles and Google Fonts
- VS Code

## Run the backend

Open PowerShell in the `backend` directory:

```powershell
mvn spring-boot:run
```

If Maven is not on PATH, verify `mvn -version` first. The ZIP currently does not include Maven Wrapper scripts.

Backend API: `http://localhost:8080`

H2 Console: `http://localhost:8080/h2-console`

Use these H2 console settings:
- JDBC URL: `jdbc:h2:file:./data/ambulance_db`
- User Name: `sa`
- Password: leave blank

The H2 file database is stored under the backend working directory in `data/`. Keep the backend terminal's working directory as `backend` when launching the app.

## Run the frontend

With the backend running, open the `frontend` folder in VS Code and use the Live Server extension on `index.html`, or serve it with any simple static web server. Avoid opening the HTML directly as a `file://` URL if your browser blocks requests.

Pages:
- `index.html` — Overview
- `tracking.html` — Live tracking simulation
- `emergencies.html` — Register, dispatch, and complete emergency calls
- `ambulances.html` — Ambulance fleet
- `hospitals.html` — Hospital list
- `history.html` — Redirects to emergency records in this starter version

## API endpoints

- `GET /api/dashboard`
- `GET /api/ambulances`
- `GET /api/hospitals`
- `GET /api/emergencies`
- `POST /api/emergencies`
- `POST /api/emergencies/{id}/dispatch`
- `POST /api/emergencies/{id}/complete`

Example emergency JSON:

```json
{
  "patientName": "Demo Patient",
  "phone": "9000000000",
  "description": "Road accident simulation",
  "priority": "CRITICAL",
  "latitude": 21.220,
  "longitude": 81.330
}
```

## Important implementation notes

- Demo ambulances and hospitals are seeded at first startup.
- H2 uses file-based persistence, so data should survive a normal application restart.
- The dispatch selector currently uses straight-line distance (Haversine formula), not road-network routing.
- A PriorityQueue DSA utility is included as a separate class; the initial dispatch API currently dispatches a selected emergency directly. Integrating a persistent priority-based dispatch queue and graph-based Dijkstra routing is a suitable next development phase.
- The map tiles require an internet connection. If tiles do not load, the rest of the app and APIs can still run.
- No authentication, role-based access, live GPS, external messaging, or production security is implemented.

## Suggested next improvements

1. Add automated controller/service tests.
2. Add an explicit dispatch history page and searchable records.
3. Implement persistent priority-queue processing and Graph + Dijkstra route planning.
4. Add validation for coordinate ranges and robust error responses.
5. Add edit/create controls for ambulances and hospitals.
6. Add authentication only after core functionality is stable.
