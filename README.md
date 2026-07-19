# 🚀 SkillMatch Dashboard

> AI-inspired Smart Job Matching Platform built for the CredX Hiring Hackathon 2.0

![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-green)
![Angular](https://img.shields.io/badge/Angular-20-red)
![AWS](https://img.shields.io/badge/AWS-EC2-orange)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Java](https://img.shields.io/badge/Java-21-red)
![License](https://img.shields.io/badge/License-MIT-blue)

---

http://54.242.160.207:4200/
website 

# 📖 Overview

SkillMatch Dashboard is a cloud-hosted job matching platform that intelligently connects students with relevant jobs and internships based on:

- Skills
- GPA
- Work Authorization
- Eligibility Requirements

Unlike a traditional job portal, SkillMatch explains **why** a job matches a student profile using a transparent rule-based scoring engine.

Developed as part of **CredX Hiring Hackathon 2.0**.

---

# 🎯 Problem Statement

Build a Smart Job Matching Dashboard where students can

- Create profile
- Add skills
- Add GPA
- Add work authorization
- Discover relevant jobs
- View explainable match scores

---

# ✨ Features

## Student Profile

- Create Profile
- GPA Entry
- Work Authorization
- Skills

## Job Listings

- Seeded Jobs
- Live Remote Jobs
- Match Percentage
- Explain Match

## Matching Engine

Weighted score using

- Skill Overlap
- GPA
- Work Authorization

## Explainable AI

Each recommendation explains

Example

Matched because:

✔ Java

✔ Spring Boot

✔ GPA above requirement

✔ Work authorization compatible

---

# ☁ Cloud Deployment

Backend is deployed on

AWS EC2 Instance

Frontend communicates with deployed REST API.

---

# 🏗 Architecture

(Student)

↓

Angular Frontend

↓

Spring Boot REST API

↓

Matching Service

↓

PostgreSQL Database

↓

Remotive Jobs API

---

# 🛠 Tech Stack

Frontend

- Angular
- TypeScript
- HTML
- CSS

Backend

- Spring Boot
- Java
- Maven

Database

- PostgreSQL

Cloud

- AWS EC2

External API

- Remotive Jobs API

---

# 📂 Project Structure

frontend/

backend/

docs/

README.md

---

# 🚀 Getting Started

## Backend

```bash
cd backend

mvn spring-boot:run
```

## Frontend

```bash
cd frontend

npm install

ng serve
```

---

# 🔗 REST APIs

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /students | Create Student |
| GET | /students/{id}/matches | Get Job Matches |
| GET | /jobs | Fetch Jobs |

---

# 🎯 Matching Algorithm

Overall Match Score

= Skills (60%)

+ GPA (20%)

+ Work Authorization (20%)

The platform also generates an explanation for every recommendation.

---

# ☁ AWS Deployment

Application deployed on

AWS EC2

Java Runtime

Spring Boot

Public REST APIs

---

# 🔒 Security

- Input Validation
- REST Architecture
- Error Handling
- Exception Handling

---

# 📈 Future Enhancements

- Resume Upload
- Advanced Filters
- Recruiter Dashboard
- Authentication
- Machine Learning Matching
- Email Notifications

---

# 📸 Screenshots

(Add screenshots here)

---

# 🎥 Demo

(Add YouTube Video)

---

# 👨‍💻 Developer

Saad Iqbal Chavhan

Computer Science (IoT)

PRMIT&R

GitHub

https://github.com/saadiqbal09

---

# 📜 License

MIT License
