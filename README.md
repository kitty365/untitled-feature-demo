# untitled_feature

A community platform for musicians with a special focus on producers — the people whose work behind the scenes often goes unrecognized. Built as a prototype for a Full-Stack Web Development module.

## Features

- **Inspiration** — Random producer spotlights via the Genius API
- **Collaboration** — Protected "Spaces" with real-time messaging and audio sharing
- **Networking** — Genre-based matching algorithm to connect artists with similar styles
- **Studio Search** — Find nearby recording studios via Overpass API geolocation
- **Feed** — Share posts with lyrics, locations, and media

## Tech Stack

- Java 21, Spring Boot, Spring MVC
- Thymeleaf (server-side rendering)
- MySQL (H2 embedded for demo)
- Genius API integration
- Argon2 password hashing
- Docker deployment on Render

## Demo

The live demo runs with an embedded H2 database and pre-seeded data (11 artists, 16 genres, 3 spaces).
No login required — a demo user is auto-assigned.

**Live:** [untitled-feature-demo.onrender.com](https://untitled-feature-demo.onrender.com)

## Running Locally

```bash
cd untitled_feature
./mvnw spring-boot:run -Dspring-boot.run.profiles=demo
```

Or with Docker:

```bash
docker build -t untitled-feature .
docker run -p 8080:8080 untitled-feature
```
