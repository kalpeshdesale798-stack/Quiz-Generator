# 🎓 QuizForge — College Quiz Generator System

A full-stack college quiz platform built with **Vanilla HTML/CSS/JS** (frontend) and **Java Spring Boot + MongoDB** (backend).

---

## 📁 Project Structure

```
college-quiz-system/
├── frontend/
│   ├── index.html                    ← Login page
│   ├── css/
│   │   └── styles.css                ← All styles
│   ├── js/
│   │   ├── app.js                    ← Shared utilities (session, toast, loader)
│   │   └── api.js                    ← All fetch() API calls + mock data
│   └── pages/
│       ├── register.html             ← Registration page
│       ├── dashboard-student.html    ← Student dashboard
│       ├── dashboard-teacher.html    ← Teacher dashboard
│       ├── quiz.html                 ← Quiz attempt + timer
│       ├── result.html               ← Score + answer review
│       ├── history.html              ← Student attempt history
│       ├── create-quiz.html          ← Create/Edit quiz form
│       ├── manage-quizzes.html       ← Teacher quiz list
│       └── student-results.html     ← Teacher view of all attempts
│
└── backend/
    ├── pom.xml                       ← Maven dependencies
    └── src/main/
        ├── resources/
        │   └── application.properties
        └── java/com/quizapp/
            ├── CollegeQuizApplication.java
            ├── config/
            │   ├── CorsConfig.java
            │   └── GlobalExceptionHandler.java
            ├── model/
            │   ├── User.java
            │   ├── Quiz.java
            │   ├── Question.java
            │   ├── Attempt.java
            │   └── AuthDTOs.java
            ├── repository/
            │   ├── UserRepository.java
            │   ├── QuizRepository.java
            │   └── AttemptRepository.java
            ├── service/
            │   ├── AuthService.java
            │   ├── QuizService.java
            │   └── AttemptService.java
            └── controller/
                ├── AuthController.java
                ├── QuizController.java
                └── AttemptController.java
```

---

## ⚙️ Prerequisites

| Tool | Version | Download |
|------|---------|----------|
| Java JDK | 17+ | https://adoptium.net |
| Maven | 3.8+ | https://maven.apache.org |
| MongoDB | 6.0+ | https://www.mongodb.com/try/download/community |
| MongoDB Compass | Latest | https://www.mongodb.com/products/compass |

---

## 🚀 Setup & Run

### Step 1 — Start MongoDB

Make sure MongoDB is running locally on the default port:
```bash
# On macOS/Linux
mongod --dbpath /data/db

# On Windows (run as Administrator)
mongod

# Or if installed as a service, it may already be running
```

Open **MongoDB Compass** and connect to: `mongodb://localhost:27017`

The database `college_quiz_db` will be **auto-created** by Spring Boot on first run.

---

### Step 2 — Start the Backend

```bash
cd college-quiz-system/backend

# Build and run
mvn spring-boot:run

# Or build a JAR first
mvn clean package -DskipTests
java -jar target/college-quiz-backend-1.0.0.jar
```

You should see:
```
========================================
  QuizForge Backend started on :8080
========================================
```

**Test the API is alive:**
```bash
curl http://localhost:8080/api/quizzes
```

---

### Step 3 — Open the Frontend

Since this is plain HTML/CSS/JS (no build step needed), just open the files:

**Option A — Direct browser open:**
```
Open: college-quiz-system/frontend/index.html
```

**Option B — Use VS Code Live Server (recommended):**
1. Install the "Live Server" extension in VS Code
2. Right-click `index.html` → Open with Live Server
3. All relative paths will work correctly

**Option C — Python simple server:**
```bash
cd college-quiz-system/frontend
python3 -m http.server 3000
# Then open: http://localhost:3000
```

---

## 🔑 Demo Credentials (Offline Mode)

The frontend includes a **built-in offline fallback** with mock data — it works even without the backend running.

| Role | Email | Password |
|------|-------|----------|
| Student | student@demo.com | demo123 |
| Teacher | teacher@demo.com | demo123 |

When the backend IS running, use the register page to create real accounts.

---

## 🌐 REST API Reference

### Auth
| Method | Endpoint | Body | Description |
|--------|----------|------|-------------|
| POST | `/api/auth/register` | `{name, email, password, role}` | Register user |
| POST | `/api/auth/login` | `{email, password}` | Login user |

### Quizzes
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/quizzes` | Get all quizzes |
| GET | `/api/quizzes/{id}` | Get quiz by ID |
| GET | `/api/quizzes/teacher/{teacherId}` | Get teacher's quizzes |
| POST | `/api/quizzes` | Create new quiz |
| PUT | `/api/quizzes/{id}` | Update quiz |
| DELETE | `/api/quizzes/{id}` | Delete quiz |

### Attempts
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/attempts` | Submit quiz attempt |
| GET | `/api/attempts` | Get all attempts |
| GET | `/api/attempts/{id}` | Get single attempt |
| GET | `/api/attempts/student/{studentId}` | Get student's history |
| GET | `/api/attempts/quiz/{quizId}` | Get attempts for a quiz |

---

## 📄 Sample API Payloads

**Register:**
```json
POST /api/auth/register
{
  "name": "Rahul Mehta",
  "email": "rahul@college.edu",
  "password": "secure123",
  "role": "STUDENT"
}
```

**Create Quiz:**
```json
POST /api/quizzes
{
  "title": "Introduction to Java",
  "subject": "Computer Science",
  "duration": 15,
  "teacherId": "t123",
  "teacherName": "Prof. Sharma",
  "questions": [
    {
      "questionText": "Which keyword is used to define a class in Java?",
      "options": ["class", "define", "object", "struct"],
      "correctAnswer": "class"
    }
  ]
}
```

**Submit Attempt:**
```json
POST /api/attempts
{
  "studentId": "s123",
  "studentName": "Rahul Mehta",
  "quizId": "quiz_id_here",
  "answers": ["class", "O(log n)", "Merge Sort"]
}
```

---

## 🗄️ MongoDB Collections

After running the app and creating some data, you'll see these collections in Compass:

**`users`** — Registered students and teachers
**`quizzes`** — Quiz documents with embedded questions array
**`attempts`** — Student submissions with scores

---

## 🎨 Features Summary

### Student
- ✅ Register / Login
- ✅ Browse available quizzes (with search)
- ✅ Take quiz with countdown timer
- ✅ Auto-submit when time runs out
- ✅ View score + answer review with correct answers
- ✅ View full attempt history with grade labels

### Teacher
- ✅ Register / Login
- ✅ Dashboard with stats (quizzes, attempts, avg score)
- ✅ Create quiz with unlimited dynamic questions
- ✅ Edit existing quizzes
- ✅ Delete quizzes
- ✅ View all student attempts with filter by quiz

---

## 🛠 Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | HTML5, CSS3, Vanilla JavaScript |
| Backend | Java 17, Spring Boot 3.2 |
| Database | MongoDB 6+ (via MongoDB Compass) |
| ORM | Spring Data MongoDB |
| Build | Maven |

---

## 💡 Notes

- **No JWT** is used — session is stored in `localStorage` (suitable for college project demo)
- Passwords are stored as plain text — for production, use `BCryptPasswordEncoder`
- The frontend works fully offline using built-in mock data fallback
- All backend errors return clean JSON `{ "message": "...", "status": 400 }`
