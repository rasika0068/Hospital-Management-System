# Hospital Management System – DevOps Project

A Java 21 and Spring Boot-based Hospital Management System upgraded with REST APIs, MySQL database integration, Docker containerization, and GitHub Actions CI/CD.

## Tech Stack

- **Backend:** Java 21, Spring Boot 3.5.9
- **Build Tool:** Maven
- **Database:** MySQL 8.4
- **Containerization:** Docker, Docker Compose
- **CI/CD:** GitHub Actions
- **Image Registry:** Docker Hub
- **Version Control:** Git and GitHub

## Features

- Patient management – Create, view, update, and delete patients.
- Doctor management – Manage doctor records.
- Appointment management – Schedule and manage appointments.
- Billing API – Calculate consultation and medicine charges.
- Health endpoint – Check application availability.
- MySQL persistence using Spring Data JPA.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/health` | Application health check |
| POST | `/api/patients` | Add patient |
| GET | `/api/patients` | View patients |
| PUT | `/api/patients/{id}` | Update patient |
| DELETE | `/api/patients/{id}` | Delete patient |
| POST | `/api/doctors` | Add doctor |
| GET | `/api/doctors` | View doctors |
| POST | `/api/appointments` | Create appointment |
| GET | `/api/appointments` | View appointments |
| GET | `/api/billing/{patientId}/{doctorId}` | Generate billing details |

## Run with Docker Compose

1. Clone the repository:

   ```bash
   git clone -b devops-upgrade https://github.com/rasika0068/Hospital-Management-System.git
   cd Hospital-Management-System
   ```

2. Create a `.env` file with your database credentials:

   ```env
   DB_USERNAME=hospital_user
   DB_PASSWORD=your_database_password
   MYSQL_ROOT_PASSWORD=your_root_password
   ```

3. Start the application:

   ```bash
   docker compose up -d --build
   ```

4. Test the application:

   ```bash
   curl http://localhost:8082/health
   ```

## CI/CD Pipeline

GitHub Actions automates:

1. Source code checkout.
2. Java 21 setup.
3. Maven build and verification.
4. Docker image build.
5. Docker Hub authentication.
6. Docker image publishing with `latest` and commit SHA tags.

Docker Hub image:

`rasika2930/hospital-management-system:latest`

## Docker Commands

```bash
docker compose ps
docker compose logs -f
docker compose down
```

## Developer

**Rasika Vasule**

- GitHub: https://github.com/rasika0068
- LinkedIn: https://linkedin.com/in/rasika-vasule
