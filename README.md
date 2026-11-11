# 🏆 Kreeda-Prerana Scout  
### AI-Powered Sports Talent Tracking System

![Android](https://img.shields.io/badge/Platform-Android-green)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple)
![Firebase](https://img.shields.io/badge/Database-Firebase-orange)
![AI](https://img.shields.io/badge/AI-Rule--Based-blue)
![Status](https://img.shields.io/badge/Status-Completed-success)

---

## 📌 Overview

**Kreeda-Prerana Scout** is an Android application developed to identify and nurture hidden sports talent among school students, especially in rural areas where structured performance tracking is often unavailable.

The application works as a **digital sports scout**, helping teachers and coaches:

- Register athletes
- Track sprint and sports performance
- Log sports trials
- Analyze performance growth
- Generate AI-based insights
- Rank athletes using leaderboards
- Import athlete records through CSV

The system helps convert raw athletic performance into measurable sports intelligence.

---

# 🚨 Problem Statement

Talented young athletes in schools often go unnoticed because there is no structured system to record:

- Sprint timings
- Stamina
- Jump performance
- Sports milestones

Without performance history, coaches cannot identify students with long-term athletic potential.

**Kreeda-Prerana Scout solves this problem by maintaining digital sports records and performance analytics.**

---

# 🎯 Objectives

- Digitize sports talent identification
- Maintain athlete performance history
- Support grassroots sports scouting
- Enable quick athlete registration
- Provide performance-based recommendations
- Promote healthy competition using leaderboards

---

# ✨ Features

## 👤 1. Add Athlete

Teachers can register athletes with:

- Name
- Age
- Sport
- School
- Sprint performance
- Jump distance
- Stamina score

Data is securely stored in **Firebase Firestore**.

---

## 👥 2. View Athletes

Displays all athlete records including:

- Athlete Name
- Age
- Sport
- School
- Performance data

Fetched dynamically from Firebase database.

---

## ⏱️ 3. Sprint Timer

A stopwatch-based sprint tracking module.

### Features:
✅ Start  
✅ Pause  
✅ Reset  
✅ Save Sprint Time

Used for measuring athlete sprint performance.

---

## 📋 4. Trial Logger

A unified sports performance logger.

Teachers can:

- Select athlete
- Select sports test
- Log score

Supported activities:

- Sprint
- Long Jump
- Stamina
- Kabaddi Endurance
- 100m Run

This avoids creating separate modules for every sport.

---

## 📂 5. CSV Athlete Import

Allows bulk import of athlete records.

Teachers can upload a CSV file containing:

```csv
name,age,sport,school,sprintTime,jumpDistance,staminaScore
```

This helps quickly onboard an entire classroom of students.

---

## 🏅 6. Leaderboard System

Ranks athletes based on performance.

### Uses sorting logic for:
- Fastest Sprint
- Highest Jump
- Best Stamina

Encourages healthy sports competition.

---

## 🤖 7. AI Insights (Rule-Based AI)

The system uses **Rule-Based AI** to analyze athlete performance.

### Example Rules

```text
Sprint < 12 sec
→ Sprint Champion
```

```text
Jump Distance > 5m
→ Jump Master
```

```text
Stamina > 80
→ District-Level Potential
```

AI automatically generates recommendations for coaches.

---

## 📈 8. Talent Analytics

Performance growth visualization using graphs.

Tracks:

- Sprint improvements
- Athlete growth trends
- Historical performance

Built using **MPAndroidChart**.

---

# 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| Kotlin | Android App Logic |
| XML | UI Design |
| Android Studio | IDE |
| Firebase Firestore | Cloud Database |
| Firebase Authentication | Login System |
| Rule-Based AI | Performance Insights |
| MPAndroidChart | Graph Visualization |
| Git & GitHub | Version Control |
| REST APIs | App ↔ Firebase Communication |

---

# 🧠 Why Rule-Based AI?

Instead of heavy Machine Learning models, the project uses **Rule-Based AI**.

### Why?

- Lightweight
- Fast
- No training data required
- Easy Android integration

The system compares athlete performance against predefined sports benchmark values.

Example:

```text
If sprint < 12 sec
→ Strong Athlete
```

---

# 🏗️ System Architecture

```text
Android App (Frontend)
        ↓
 Firebase Backend
        ↓
Firebase Firestore Database
        ↓
AI Analysis + Leaderboard + Graph Analytics
```

---

# 📸 Screenshots

## Dashboard

<img width="687" height="698" alt="image" src="https://github.com/user-attachments/assets/44d5219e-21f1-4916-a8e8-0467af28ed80" />


---

## Add Athlete

<img width="687" height="698" alt="image" src="https://github.com/user-attachments/assets/64150183-ac6f-433d-9fc6-269c7fcc62f2" />

---

## View Athletes

<img width="712" height="683" alt="image" src="https://github.com/user-attachments/assets/257004cd-f3c9-4642-b6b1-84cc07995a45" />

---

## Sprint Timer

![Sprint Timer](screenshots/sprint-timer.png)

---

## Trial Logger

![Trial Logger](screenshots/trial-logger.png)

---

## Leaderboard

<img width="712" height="683" alt="image" src="https://github.com/user-attachments/assets/cbdbeb03-2347-471d-9091-fe57eaa295fb" />


---

## AI Insights
<img width="642" height="700" alt="image" src="https://github.com/user-attachments/assets/029be769-eff0-4755-ba2b-3e8c3d7b473a" />


---

## Talent Analytics

<img width="642" height="700" alt="image" src="https://github.com/user-attachments/assets/20eb5e8d-01ea-4125-be7f-5f9c59909c73" />


---

# ⚙️ Installation & Setup

## Step 1: Clone Repository

```bash
git clone https://github.com/your-username/KreedaPreranaScout.git
```

---

## Step 2: Open in Android Studio

Open project folder inside Android Studio.

---

## Step 3: Firebase Setup

1. Create Firebase Project  
2. Enable Firestore Database  
3. Enable Authentication  
4. Download:

```text
google-services.json
```

5. Add file to:

```text
app/
```

---

## Step 4: Sync Gradle

Click:

```text
Sync Now
```

---

## Step 5: Run App

Use:

- Android Emulator
OR
- Physical Android Device

---

# 🌍 Real-World Impact

### Khelo India Support
Helps identify sports talent early.

### Equal Opportunity
Students in rural schools can maintain digital sports records.

### Sports Analytics
Allows performance tracking and athlete improvement monitoring.

---

# 🚀 Future Enhancements

- Real AI/ML performance prediction
- Injury risk analysis
- GPS sports tracking
- Wearable device integration
- District-level athlete recommendation system

---

# 👩‍💻 Author

**Bhumika S**  
Computer Science Engineering Student  
Bangalore Institute of Technology

### GitHub
https://github.com/bhumika954

### LinkedIn
https://linkedin.com/in/bhumika-s-b464b8286

---

## ⭐ If you like this project, consider starring the repository!
