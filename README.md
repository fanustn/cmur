CMUR is a standalone microservice extracted from the existing TNCOMP project. It provides two main modules: CM and UR, both accessible via a user-facing Angular frontend. 
The backend is built with Spring Boot and receives REST API calls from the main TNCOMP system. This separation allows CMUR to function independently while remaining integrated with
 TNCOMP's architecture.

/cmur
│
├── angular/            # Angular 20.0.2 Frontend
│   ├── src/
│   │   ├── app/
│   │   │   ├── cm/     # CM module components
│   │   │   ├── ur/     # UR module components
│   │   │   └── app.component.ts, etc.
│   │   └── index.html  # Entry point with CM and UR modules
│
├── springboot/         # Spring Boot 3.x Backend
│   ├── src/main/java/
│   │   └── com/cmur/...  # Controllers, services, configuration
│
└── README.md

 Tech Stack
•	Frontend: Angular CLI 20.0.2, Node.js 20.19.2, NPM 10.8.2
•	Backend: Spring Boot (Java 17), REST API
•	Integration: REST communication with TNCOMP main service

 High-Level Workflow
1.	API Request: TNCOMP sends a REST call to the CMUR backend.
2.	Verification: CMUR checks the source (e.g., header auth or token verification).
3.	Routing: Upon validation, the Angular frontend displays two buttons: CM and UR.
4.	Navigation: Clicking a button routes to the respective module page.
5.	Interaction: The user interacts with CM or UR features (forms, views, etc.).

  Setup Instructions for running

Frontend (Angular)
- terminal/bash

cd angular
npm install 
ng serve

Backend (Spring Boot)
- terminal/bash
cd springboot
./mvnw clean install 
java -jar target/cmur-*.jar  

 Roadmap(current)
•	[ ] Complete CM/UR module UI and routing
•	[ ] Secure communication with TNCOMP
•	[ ] Add request validation and logging
•	[ ] Integrate backend services with frontend modules
