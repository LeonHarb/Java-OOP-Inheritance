# Java OOP – Inheritance Assignments

A set of Java labs that practice **inheritance, polymorphism, method overriding, and aggregation**.  
Includes: (1) `GradedActivity`/`Essay`, (2) `CourseGrades` with multiple assessment types, and (3) a `Vehicle` class hierarchy.

---

## 📘 Projects

### 1) Essay / GradedActivity
**Files:** `GradedActivity.java`, `Essay.java`, `TestEssay.java`

- `GradedActivity`: base class storing a numeric score and computing the letter grade.
- `Essay extends GradedActivity`: score is derived from four components  
  - Grammar (30), Spelling (20), Length (20), Content (30) → **max 100**  
- `TestEssay`: builds an `Essay`, sets component points, prints total score & letter grade.

**Concepts:** inheritance, composition of a score from sub-scores, letter grade mapping.

---

### 2) CourseGrades Aggregation
**Files:** `GradedActivity.java`, `PassFailExam.java`, `FinalExam.java`, `Essay.java`, `CourseGrades.java`, `TestCourseGrades.java`

- `CourseGrades`: holds a `GradedActivity[] grades` (size 4):
  0) Lab (`GradedActivity`)  
  1) Pass/Fail exam (`PassFailExam`) – min passing score = 70  
  2) Essay (`Essay`)  
  3) Final exam (`FinalExam`) – e.g., 50 questions  
- Setters: `setLab`, `setFailExam`, `setEssay`, `setFinalExam`
- `toString()` returns numeric scores and letter grades for each element.

**Concepts:** array of base-class references (polymorphism), aggregation, overriding `toString()`.

---

### 3) Vehicle Hierarchy
**Files:** `Vehicle.java`, `Automobile.java`, `Car.java`, `Truck.java`, `Tank.java`, `TestVehicle.java`

- `Vehicle` (base): `year:int`, `weight:double` + accessors & `toString()`
- `Automobile extends Vehicle`: `licensePlate:String`, `make:String`
- `Car extends Automobile`: `maxPassengers:int`
- `Truck extends Automobile`: `towCapacity:double`
- `Tank extends Vehicle`: `armorWidth:double`
- `TestVehicle`: instantiates several vehicles and prints via overridden `toString()`.

**Concepts:** multi-level inheritance, specialization, method overriding, clean object printing.

---

## 🛠️ Technologies
- Java 8+  
- Standard library (`java.util.*` if needed)

---

## ▶️ How to Build & Run

```bash
# from repo root
javac -d bin src/*.java

# run individual drivers
java -cp bin TestEssay
java -cp bin TestCourseGrades
java -cp bin TestVehicle
