# LinkLite

A simple URL shortener with a React frontend and a Spring Boot backend.

- **Frontend:** React + Vite
- **Backend:** Spring Boot (Java), Spring Security + JWT
- **Database:** MySQL

## Features

- User registration and login (JWT-based auth)
- Create short links, view your links, and track click counts
- Redirect short codes to the original URL
- Optional link expiry
- Admin dashboard (seeded admin account)

## Project structure

```text
LinkLite/
├── backend/    # Spring Boot API (port 8080)
└── frontend/   # React + Vite app (port 5173)
```

## Prerequisites (Windows)

Install the following before running the project:

1. **Java JDK 25** (the backend is configured with `<java.version>25</java.version>` in `backend/pom.xml`)
2. **Maven** (or use your IDE's Maven support)
3. **Node.js** (LTS recommended) and **npm**
4. **MySQL Server** (running locally)

Make sure `java`, `mvn`, `node`, and `npm` are available in your terminal:

```powershell
java -version
mvn -version
node -v
npm -v
```

## 1. Start MySQL

Make sure your local MySQL server is running.

By default, the backend connects to:

- Host: `localhost`
- Port: `3306`
- Database: `linklite` (created automatically if it does not exist)
- Username: `root`
- Password: `root`

These defaults are defined in `backend/src/main/resources/application.properties` and can be overridden with environment variables.

## 2. Run the backend

Open a terminal (PowerShell) in the project folder:

```powershell
cd backend
mvn spring-boot:run
```

The API will start at: `http://localhost:8080`

On startup, Spring Boot runs `backend/src/main/resources/schema.sql` to create the required tables (if they do not already exist).

### Optional: backend environment variables

You can override defaults in PowerShell before starting the backend:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/linklite?createDatabaseIfNotExist=true"
$env:DB_USER="root"
$env:DB_PASSWORD="your_password"
$env:JWT_SECRET="change-this-to-a-long-random-string-of-32-plus-chars"
$env:JWT_EXPIRY_MINUTES="120"
$env:ADMIN_USERNAME="admin"
$env:ADMIN_PASSWORD="admin12345"
$env:FRONTEND_ORIGIN="http://localhost:5173"
$env:BASE_URL="http://localhost:8080"
mvn spring-boot:run
```

> Note: `JWT_SECRET` should be a long random string (32+ characters) for real use.

## 3. Run the frontend

Open a second terminal:

```powershell
cd frontend
npm install
npm run dev
```

The app will start at: `http://localhost:5173`

The frontend API base URL is currently set to `http://localhost:8080` in `frontend/src/api.js`.

## 4. Use the app

1. Open `http://localhost:5173` in your browser.
2. Register a new user, or sign in.
3. Create and manage short links from the dashboard.

### Default admin account

An admin user is seeded on backend startup using these values (defaults):

- Username: `admin`
- Password: `admin12345`

(You can change these with `ADMIN_USERNAME` and `ADMIN_PASSWORD`.)

## Build (optional)

### Backend jar

```powershell
cd backend
mvn clean package
```

### Frontend production build

```powershell
cd frontend
npm run build
npm run preview
```

## Troubleshooting

- **MySQL connection error:** confirm MySQL is running and the `DB_*` values match your local MySQL credentials.
- **Java version error:** this project is configured for Java 25 in `backend/pom.xml`. Install JDK 25, or update `<java.version>` to a version installed on your machine (only if compatible with your setup).
- **Port already in use:** stop the process using port `8080` (backend) or `5173` (frontend), or change the port.
- **CORS / frontend can't reach API:** make sure backend is running on `http://localhost:8080` and `FRONTEND_ORIGIN` matches the frontend URL.
- **Login/session issues:** clear browser local storage for the site and sign in again.