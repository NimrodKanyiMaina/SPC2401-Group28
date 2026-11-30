# KYUCampusGrade — Distributed Grading Service (Java RMI)

**Course:** SPC 2401: Distributed Operating Systems (Kirinyaga University)  
**Group:** Group 28

## Project Structure

- `/src` — Java RMI source code (`common`, `server`, `client`)
- `/tests` — Automated unit tests (`MarksStoreTest.java`)
- `/docs` — Final PDF report and architecture diagrams
- `/evidence` — Terminal screenshots and execution logs
- `TEAM.md` — Group members, registration numbers, and roles

## Prerequisites

- Java JDK 17 or 21 (`javac` and `java` available on `PATH`)

## 1. Build (Compile)

Run from the repository root:

### Windows (PowerShell / CMD)
```powershell
mkdir out -ErrorAction SilentlyContinue
javac -d out src\common\*.java src\server\*.java src\client\*.java tests\*.java