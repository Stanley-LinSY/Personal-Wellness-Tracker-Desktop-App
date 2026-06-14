# 🏃 Personal Wellness Assistance — Desktop App

A **JavaFX desktop application** for tracking daily wellness goals including calories, exercise, and sleep. Built with a "Design First, Code Second" philosophy — featuring gamification, scientific health calculations, and a badge reward system.

> OOP Mini Project · Singapore Polytechnic · ET0706 · Semester 1 AY2023/24  
> Author: **Stanley Lin**

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [App Flow](#app-flow)
- [Tech Stack](#tech-stack)
- [Database Design](#database-design)
- [Class Architecture](#class-architecture)
- [Health Calculations](#health-calculations)
- [Setup & Installation](#setup--installation)
- [Project Structure](#project-structure)

---

## Overview

Personal Wellness Assistance solves the problem of individuals struggling to track and manage their health data effectively. It provides a centralised platform for monitoring exercise, nutrition, and sleep — and motivates users through gamification and a badge reward system.

<img src="flowchart.svg" alt="App Flowchart" width="700"/>

---

## Features

### 🔐 Authentication
- Login and signup with full input validation
- Password requires minimum length and an uppercase letter
- Gender and age captured at signup — used in health calculations

### 🎮 Gamified Exerciser Quiz
A personalised **"What type of exerciser are you?"** quiz that reveals the user's avatar based on their choices (food and activity preferences). Forms a bond between the user and the app. Quiz is taken once per account.

### 📊 Health Attribute Input
Users enter their **height**, **weight**, and **weekly activity level** — the app calculates personalised optimal targets for the day.

### 🧮 Science-Based Optimal Guide
Displays recommended daily targets for:
- **Calories** — using the Harris-Benedict equation + activity multiplier
- **Exercise duration** — derived from TDEE and activity level
- **Sleep hours** — based on age

### 📝 Daily Health Tracker
Users log their actual calories, exercise minutes, and sleep hours. A **shortcoming notice** page then shows the gap between actual and optimal.

### 📅 Past Week Record
Visual table showing the past 7 days of calories, exercise, and sleep — so users can spot patterns in their habits.

### 🏆 Trophy Shelf (Easter Egg)
When a user meets **all 3 daily targets** (calories, exercise, sleep), they earn a badge. Badges accumulate on a trophy shelf, gamifying long-term habit-building.

---

## App Flow

```
Login / Sign Up
      │
      ▼
Gamified Exerciser Quiz  ──(already taken)──▶ Skip
      │
      ▼
Health Attributes Input (height, weight, activity level)
      │
      ▼
Optimal Guide Display (calories / exercise / sleep targets)
      │
      ▼
Daily Health Tracker Input (actual values)
      │
      ▼
Shortcoming Notice (gap between actual and optimal)
      │
   All Met? ──Yes──▶ Achievement Notice ──▶ Trophy Shelf
      │
      No
      │
      ▼
Past Week Record
```

---

## Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Java |
| UI Framework | JavaFX (FXML) |
| Database | MySQL 8 |
| DB Connector | `mysql-connector-j-8.1.0` |
| UI Design | Figma (wireframes), CSS (strict color palette) |
| IDE | IntelliJ IDEA / NetBeans |

**UI Color Palette:** [Natural Blue Sky](https://www.schemecolor.com/natural-blue-sky.php) — applied consistently across all scenes via CSS.

---

## Database Design

Two tables store all user and daily data.

### `user_details`

| Column | Type | Description |
|--------|------|-------------|
| `userID` | TINYINT (PK, auto-increment) | Unique user identifier |
| `username` | VARCHAR(45) | Login username |
| `password` | VARCHAR(45) | Login password |
| `gender` | VARCHAR(10) | Used in BMR calculation |
| `age` | INT | Used in sleep and BMR calculations |
| `quiz_taken` | TINYINT | `0` = not taken, `1` = taken (skip quiz on future logins) |
| `badge` | INT | Count of days all 3 targets were met |

### `daily_input`

| Column | Type | Description |
|--------|------|-------------|
| `inputID` | INT (PK, auto-increment) | Row identifier |
| `userID` | TINYINT (FK → `user_details`) | Links record to a user |
| `calories` | VARCHAR(45) | Actual daily calorie intake |
| `exercise` | VARCHAR(45) | Actual exercise duration (minutes) |
| `sleep` | VARCHAR(45) | Actual sleep hours |
| `entry_datetime` | DATETIME | Timestamp of submission |

---

## Class Architecture

<img src="UMLOOP.svg" alt="UML Class Diagram" width="800"/>

### Interfaces
| Interface | Purpose |
|-----------|---------|
| `Guessing4ControllerInterface` | Enforces `setClickInfoWrapper()` on the final quiz controller |
| `UserSignupHandler` | Defines the `handleSignup()` contract for signup logic |

### Abstract Class
| Class | Purpose |
|-------|---------|
| `LabelController` | Base class for controllers managing health-metric labels; declares `getCaloriesLabel()`, `getExerciseLabel()`, `getSleepLabel()` |

### Key Classes

| Class | Purpose |
|-------|---------|
| `Main` | JavaFX entry point |
| `SampleController` | Login/signup UI and authentication via `DatabaseHandler` |
| `DatabaseHandler` | All MySQL operations (signup, login, badge updates, data retrieval) |
| `Session` | Stores the logged-in user's ID across scenes |
| `HECCalculator` | Harris-Benedict calculations for BMR, calories, exercise, and sleep |
| `HWAforTheDayController` | Health attribute input page; triggers calculations |
| `HECoptimalGuideController` | Displays calculated optimal targets; extends `LabelController` |
| `HECforTheDayController` | Daily actual input page; computes gaps vs optimal |
| `ShortComingNoticeController` | Shows shortfall/surplus per metric; routes to achievement or past week |
| `PastWeekRecordController` | Displays 7-day history; extends `LabelGetter` |
| `ThrophyShelfController` | Trophy shelf with badge visualisation |
| `AchievementNoticeController` | Achievement unlock notice; increments badge in DB |
| `Guessing1–4Controller` | Multi-page quiz flow; passes `ClickInfoWrapper` between pages |
| `UserSignupManager` | Signup orchestration using `UserValidator` and `UserSignupHandler` |
| `UserValidator` | Static validation methods (username, password, gender, age) |
| `LabelSetter` | Static helpers to format and set label text with units or "Met" |
| `LabelGetter` | Extends `LabelController`; provides concrete label instances |
| `ClickInfo` / `ClickInfoWrapper` | Tracks user quiz choices across pages |

### SOLID Principles Applied

| Principle | Example |
|-----------|---------|
| **SRP** | `DatabaseHandler` handles only DB ops; `HECCalculator` handles only health math; `UserValidator` handles only input validation |
| **OCP** | `HECCalculator` can be extended with new health metrics without modifying existing methods |
| **LSP** | `LabelGetter` and `LabelSetter` are substitutable for `LabelController` instances |
| **ISP** | `UserSignupHandler` defines only one method; `Guessing4ControllerInterface` defines only one method |
| **DIP** | `UserSignupManager` depends on `UserSignupHandler` interface, not a concrete class |

---

## Health Calculations

### Basal Metabolic Rate (Harris-Benedict Equation)

**Male:**
```
BMR = 88.362 + (13.397 × weight_kg) + (4.799 × height_cm) − (5.677 × age)
```

**Female:**
```
BMR = 447.593 + (9.247 × weight_kg) + (3.098 × height_cm) − (4.330 × age)
```

### Daily Calorie Recommendation

| Activity Level | Multiplier |
|---------------|-----------|
| Sedentary | BMR × 1.2 |
| Lightly Active (1–3 days/week) | BMR × 1.375 |
| Moderately Active (3–5 days/week) | BMR × 1.55 |
| Very Active (6–7 days/week) | BMR × 1.725 |
| Extra Active (twice/day training) | BMR × 1.9 |

### Sleep Recommendation
Calculated based on the user's age group (e.g., adults: 7–9 hours, teens: 8–10 hours).

---

## Setup & Installation

### Prerequisites
- Java 11+
- JavaFX SDK
- MySQL 8.x
- `mysql-connector-j-8.1.0.jar`

### Database Setup

```sql
CREATE TABLE user_details (
    userID   TINYINT(255) NOT NULL AUTO_INCREMENT,
    username VARCHAR(45)  NOT NULL,
    password VARCHAR(45)  NOT NULL,
    gender   VARCHAR(10),
    age      INT,
    quiz_taken TINYINT DEFAULT 0,
    badge    INT DEFAULT 0,
    PRIMARY KEY (userID)
);

CREATE TABLE daily_input (
    inputID        INT NOT NULL AUTO_INCREMENT,
    userID         TINYINT(255) NOT NULL,
    calories       VARCHAR(45),
    exercise       VARCHAR(45),
    sleep          VARCHAR(45),
    entry_datetime DATETIME,
    PRIMARY KEY (inputID),
    FOREIGN KEY (userID) REFERENCES user_details(userID)
);
```

### Run the App

1. Clone the repository
2. Open the project in your IDE
3. Add `mysql-connector-j-8.1.0.jar` to the classpath
4. Update the DB connection string in `DatabaseHandler.java` with your MySQL credentials
5. Run `Main.java`

---

## Project Structure

```
Personal-Wellness-Tracker-Desktop-App/
├── src/
│   ├── Main.java
│   ├── controller/
│   │   ├── SampleController.java          # Login & signup
│   │   ├── Guessing1Controller.java
│   │   ├── Guessing2Controller.java
│   │   ├── Guessing3Controller.java
│   │   ├── Guessing4Controller.java
│   │   ├── HWAforTheDayController.java    # Health attributes input
│   │   ├── HECoptimalGuideController.java # Optimal targets display
│   │   ├── HECforTheDayController.java    # Daily actual input
│   │   ├── ShortComingNoticeController.java
│   │   ├── PastWeekRecordController.java
│   │   ├── AchievementNoticeController.java
│   │   └── ThrophyShelfController.java
│   ├── model/
│   │   ├── DatabaseHandler.java
│   │   ├── HECCalculator.java
│   │   ├── Session.java
│   │   ├── UserSignupManager.java
│   │   ├── UserValidator.java
│   │   ├── ClickInfo.java
│   │   └── ClickInfoWrapper.java
│   ├── abstraction/
│   │   ├── LabelController.java           # Abstract base
│   │   ├── LabelGetter.java
│   │   └── LabelSetter.java
│   └── interfaces/
│       ├── Guessing4ControllerInterface.java
│       └── UserSignupHandler.java
├── resources/
│   ├── fxml/                              # JavaFX scene files
│   └── css/                              # Styling (blue sky palette)
├── flowchart.svg                          # App flowchart
├── UMLOOP.svg                             # UML class diagram
└── README.md
```
