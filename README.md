# 🚀 SkillMatch Dashboard

> A Smart Job Matching Dashboard built for **CredX Hiring Hackathon 2.0** — ranks job listings by genuine fit, not just filters.

![Spring Boot](https://img.shields.io/badge/SpringBoot-4.x-green)
![Angular](https://img.shields.io/badge/Angular-20-red)
![AWS](https://img.shields.io/badge/AWS-EC2-orange)
![H2](https://img.shields.io/badge/Database-H2-blue)
![Java](https://img.shields.io/badge/Java-17-red)
![License](https://img.shields.io/badge/License-MIT-blue)

**🌐 Live App:** http://54.242.160.207:4200
**📂 Repo:** https://github.com/saadiqbal09/skillmatch-dashboard

---

## 📖 Overview

SkillMatch Dashboard is a full-stack job matching platform that connects students to relevant jobs and internships based on **skills, GPA, work authorization, and location preference**.

Unlike a traditional job board that only filters listings, SkillMatch **ranks and explains** every match — showing exactly which skills matched, whether GPA requirements were met, and whether work authorization is compatible, using a transparent rule-based scoring engine (no black-box AI calls).

---

## 🎯 Problem Statement

Build a platform where students create a profile and get matched to relevant job and internship postings, with a matching experience that feels genuinely useful — a ranked, explainable set of recommendations rather than a plain filtered list.

---

## ✨ Features

### Student Profile
- Name, email, GPA, work authorization status
- Preferred location
- Skills (comma-separated input)
- Resume upload (filename captured client-side; not yet persisted server-side — see Known Limitations)

### Job Listings
- 3 manually seeded listings with real GPA/sponsorship requirements (for demonstrating full scoring logic)
- Live external listings synced from the [Remotive Jobs API](https://remotive.com/api-documentation) on load

### Matching Engine
Weighted, rule-based score computed server-side:
- **60%** — Skill overlap (case-insensitive match against listing's required skills)
- **20%** — GPA threshold met
- **20%** — Work authorization compatibility

### Explainable Results
Every match shows *why* it scored the way iy did :
Matched on: Python, SQL · GPA OK · Work auth OK → 80%
### Filters
Results can be filtered by role, location, work mode (remote/onsite/hybrid), and sponsorship requirement — applied client-side over the ranked results.

### Sorting
Results are always returned sorted highest-score-first.

---

## 🏗 Architecture

```text
            ┌────────────────────────────────┐
            │        Angular Frontend        │
            │  (Profile + Filters + Upload)  │
            └───────────────┬────────────────┘
                            │ HTTP / REST
            ┌───────────────▼────────────────┐
            │     Spring Boot REST API       │
            │  (Controllers + Services Log)  │
            └───────────────┬────────────────┘
                            │
          ┌─────────────────┼─────────────────┐
          │                 │                 │
 ┌────────▼────────┐ ┌──────▼──────────┐ ┌────▼─────────────┐
 │ MatchingEngine  │ │ Student/Profile │ │ JobFetchService  │
 │ (60/20/20 Rule) │ │  Repositories   │ │  (Remotive API)  │
 └────────┬────────┘ └──────┬──────────┘ └────┬─────────────┘
          │                 │                 │
          └─────────────────┼─────────────────┘
                            │
            ┌───────────────▼────────────────┐
            │      PostgreSQL Database       │
            │       (AWS EC2 Hosted)         │
            └────────────────────────────────┘
```


Backend and frontend are both deployed on a single AWS EC2 instance (Ubuntu), running as background processes on ports 8081 (API) and 4200 (frontend).

## 🛠 Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Frontend** | Angular 20 (standalone components), TypeScript, SCSS |
| **Backend** | Spring Boot 4.x, Java 17, Maven |
| **Database** | H2 (in-memory) — schema is standard JPA/Hibernate, swappable to PostgreSQL/MySQL with a config change only |
| **Cloud** | AWS EC2 (Ubuntu) |
| **External API**| Remotive Jobs API (public, no auth required) |

## 📂 Project Structure

```text
skillmatch-dashboard/
├── backend/
│   └── src/main/java/com/skillmatch/
│       ├── model/       # Student, Listing entities
│       ├── repository/  # JPA repositories
│       ├── service/     # MatchingService, JobFetchService
│       ├── controller/  # ApiController (all REST endpoints)
│       └── config/      # DataSeeder (seed data on startup)
├── frontend/
│   └── src/app/
│       ├── app.ts       # Root component (form, filters, results)
│       ├── app.html
│       ├── app.scss
│       └── services/    # skillmatch.ts (HTTP client)
└── README.md
```


## 🚀 Getting Started

### Backend
```bash
cd backend
./mvnw spring-boot:run
```
Runs on `http://localhost:8081`. H2 database is in-memory and reseeds automatically on every restart.

### Frontend
```bash
cd frontend
npm install
npx ng build
npx http-server dist/skillmatch-frontend/browser -p 4200
```
Runs on `http://localhost:4200`. Update the `API` constant in `src/app/services/skillmatch.ts` if your backend isn't on `localhost:8081`.

---

## 🔗 REST API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Create a student profile |
| GET | `/api/students/{id}/matches` | Get ranked, scored matches for a student |
| GET | `/api/listings?role=&location=&workMode=&sponsorship=` | Fetch listings, optionally filtered |
| POST | `/api/sync-jobs` | Trigger a fresh sync of external listings from Remotive |

---

## 🎯 Matching Algorithm 

score = (skillOverlap × 0.6) + (gpaOk ? 0.2 : 0) + (authOk ? 0.2 : 0)
i- **skillOverlap** = (number of listing's required skills the student has) ÷ (total required skills)
- **gpaOk** = student's GPA ≥ listing's minimum GPA
- **authOk** = listing doesn't require sponsorship, OR student has indicated they're open to sponsorship

All computed server-side with plain Java logic — no external AI/LLM calls, fully deterministic and explainable.

---

## ⚠️ Known Limitations / Scope Notes

- **Resume upload** captures the filename client-side for UX completeness but is not yet persisted or parsed server-side.
- **Skills input** is comma-separated text rather than a tagged multi-select UI component.
- **External listings** (via Remotive) don't include real GPA or visa sponsorship data, so those two scoring factors default to "pass" for external listings — only the 3 manually seeded listings demonstrate the full three-factor scoring range.
- **Database is H2 (in-memory)** for hackathon simplicity — resets on every backend restart. Swappable to PostgreSQL via `application.properties` for production use.

## 📈 Future Enhancements

- Server-side resume storage and parsing
- Tagged/multi-select skill input
- Recruiter-side dashboard (post listings, view matching students)
- Application tracking (mark listings as applied, track status)
- Authentication
- ML-based matching as an enhancement over rule-based scoring

---

## 📸 Screenshots

*(add screenshots here)*

## 🎥 Demo Video

*(add video link here)*

---

## 👨‍💻 Developer

**Saad Iqbal Chavhan**
B.E. Computer Science Engineering (Industrial IoT), PRMIT&R
[GitHub](https://github.com/saadiqbal09) · [LinkedIn](https://linkedin.com/in/saadiqbalchavhan)

Built for **CredX Hiring Hackathon 2.0**.

---

## 📜 License

MIT License

