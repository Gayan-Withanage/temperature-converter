# Temperature Converter — Full Stack Assignment

Spring Boot REST API + MongoDB (with API-key security) + Node/Express web client.
Matches your labs: **Practical 01 (Postman)**, **Lab 04 (REST + MongoDB)**, **Lab 05 (API Key security)**, and the **HTML/Node client** guide.

## Project layout
```
temp-converter-assignment/
├── backend/          # Spring Boot API (Java + MongoDB)
├── client/           # Node/Express web client (your "interface")
├── docker-compose.yml
└── postman_collection.json   # import this into Postman to test everything
```

## What's already done for you
- All Java classes (model, repository, service, controller, exception) from your Lab 04 + Lab 05 sheets.
- Two API keys are **auto-seeded** into MongoDB on first startup (`SUPER-SECRET-DEV-KEY-123` active, `EXPIRED-HACKER-KEY-999` inactive) — no manual Mongo Compass step needed, though you can still show that in your report if the lecturer wants it.
- A working HTML+JS interface (`client/index.html`) served by the Node/Express proxy.
- Dockerfiles for both services + a `docker-compose.yml` that also runs MongoDB.
- A Postman collection you can import directly.

---

## Option A — Easiest: run everything with Docker (recommended)

You only need **Docker Desktop** installed. No need to install Java, Maven, Node, or MongoDB yourself.

1. Install Docker Desktop: https://www.docker.com/products/docker-desktop
2. Open a terminal in the `temp-converter-assignment` folder.
3. Run:
   ```bash
   docker compose up --build
   ```
4. Wait until you see `Server running` (client) and `Tomcat started on port 8080` (backend).
5. Open:
   - Web interface: http://localhost:3000
   - Raw API: http://localhost:8080/api/temperatures/...
6. To stop: `Ctrl+C`, then `docker compose down`.

This single command starts MongoDB, the Spring Boot API, and the Node client together, already networked correctly.

---

## Option B — Run manually (if you want to follow the labs step-by-step without Docker)

1. **MongoDB**: install locally or use MongoDB Atlas (cloud, free tier). Make sure it's reachable at `mongodb://localhost:27017`.
2. **Backend**:
   ```bash
   cd backend
   mvn spring-boot:run
   ```
   (Requires Java 17+ and Maven — or just open the folder in IntelliJ/VS Code and run `TempConverterApplication.java`.)
3. **Client**:
   ```bash
   cd client
   npm install
   node server.js
   ```
4. Open http://localhost:3000

---

## Testing with Postman (matches Practical 01 + Lab 05 Exercise 3)

1. Open Postman → Import → select `postman_collection.json`.
2. Run these requests in order:
   - **Convert - Missing Key** → expect `401 Unauthorized`
   - **Convert - Invalid/Expired Key** → expect `401 Unauthorized`
   - **Convert - Valid Key** → expect `200 OK` with the saved JSON document
   - **Safety Check - Hot (F)** → expect the warning text
   - **History - All Logs** → expect a JSON array of everything you've converted
   - **History - Filter by Unit** → expect only matching-unit records

This directly demonstrates: GET/POST requests working, data persisting in MongoDB, and API-key security enforcing access — the three things your lecturer said they'll check.

---

## Verifying MongoDB storage

With Docker running, open **MongoDB Compass** and connect to `mongodb://localhost:27017`. You'll see database `tempconverterdb` with two collections:
- `temperature_logs` — every conversion you've submitted
- `api_keys` — the two seeded keys (`active: true` / `active: false`)

---

## Dockerizing — already done

Both `backend/Dockerfile` and `client/Dockerfile` are included, plus `docker-compose.yml` which also spins up MongoDB. `docker compose up --build` is the entire "dockerize the project" requirement — you don't need to write anything extra, just be ready to explain what each file does:
- `backend/Dockerfile`: multi-stage build — compiles the Spring Boot jar with Maven, then runs it on a small JRE image.
- `client/Dockerfile`: installs Node dependencies and runs `server.js`.
- `docker-compose.yml`: wires MongoDB + backend + client together on one network, in the right startup order.

---

## Uploading to GitHub

1. Create a new empty repository on GitHub (no README/gitignore — you already have them).
2. In the `temp-converter-assignment` folder:
   ```bash
   git init
   git add .
   git commit -m "Temperature converter: Spring Boot + MongoDB + API key security + Node client + Docker"
   git branch -M main
   git remote add origin https://github.com/<your-username>/<your-repo-name>.git
   git push -u origin main
   ```
3. If you're not comfortable with the command line, use **GitHub Desktop** (https://desktop.github.com): "Add Local Repository" → select this folder → "Publish repository".

A `.gitignore` is already included so you won't accidentally commit `node_modules/` or compiled `.class`/`target/` files.

---

## About the "interface" question

You already have one: the Node/Express + HTML client (`client/index.html`) in this project — a simple form to convert temperatures, check safety, and view history, talking to your secured Spring Boot API. That satisfies "make an interface" without extra tooling. If you'd later like something fancier (e.g. a React dashboard), that's a nice-to-have, not a requirement — the current client already exercises every endpoint your lecturer wants to see.

---

## Quick checklist before submission
- [ ] `docker compose up --build` runs cleanly from a fresh clone
- [ ] Postman collection: all 6 requests behave as expected
- [ ] MongoDB Compass shows both collections populated
- [ ] Code pushed to GitHub with a clear README (this one!)
- [ ] Screenshot/record a short demo of: valid convert (200), missing key (401), invalid key (401), history endpoint
