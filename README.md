# Spring Boot + React Demo

This project is a full-stack demo using Spring Boot (Java) for the backend and React (JavaScript) for the frontend.

## Features

- **Backend:** Spring Boot REST API
- **Frontend:** React app (served on port 3000)
- **Automatic Frontend Startup:** When the backend starts, it checks if the React frontend is running. If not, it runs `npm start` in the frontend directory.

## Prerequisites

- Java 17+
- Maven
- Node.js & npm

## Running the Project

1. **Start the backend:**
   ```sh
   mvn spring-boot:run
   ```
   The backend will automatically check and start the React frontend if needed.

2. **Start the frontend manually (optional):**
   ```sh
   cd frontend
   npm install
   npm start
   ```

## Project Structure

- `src/main/java/com/example/demo` — Spring Boot backend
- `frontend` — React frontend

## Notes

- Make sure your frontend is located at `frontend` inside the project root.
- The backend checks port 3000 for the React app.

