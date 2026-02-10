## Student Grade Tracker (Java)

This project showcases strong array work, algorithms and testing.

### Features

- **Student management**: Add learners with an ID and name, capture marks per subject, and view all learners with their averages.
- **Grade capture**: Store subject marks on 1D arrays inside each learner and combine them into a simple 2D grade book for class analysis.
- **Calculations**: Individual and class averages, median, mode, standard deviation and basic percentile calculations.
- **Letter grades and GPA**: Convert percentages to South African style letter grades (A–F) and a 4.0 GPA scale.
- **Sorting and searching**: Sort learners by name, ID or average and search by ID or name using classic search algorithms.
- **Grade distribution**: ASCII histogram that shows how many learners fall into A, B, C, D and F bands.
- **CSV import/export**: Load and save learner data in CSV format for quick testing and demos.

### Algorithms and Data Structures

- **Arrays**:
  - 1D arrays for subject names and marks inside `Student`.
  - 2D array in `GradeBook` for the learner × subject matrix.
  - Manual resizing of arrays when adding more marks.
  - Cloning and copying arrays to keep data safe from outside changes.
- **ArrayList and HashMap**:
  - `ArrayList<Student>` inside `GradeService` to hold the dynamic list of learners.
  - `HashMap<String, Student>` for quick lookups by learner ID.
- **Sorting algorithms** (see `SortingAlgorithms` and `SortingService`):
  - Bubble sort, selection sort, insertion sort and quick sort on primitive arrays.
  - Insertion and selection style sorts on `Student[]` for name and average.
  - Comments next to each method explain expected time and space complexity.
- **Searching algorithms** (see `SearchAlgorithms` and `SearchService`):
  - Linear search on `String[]` for names.
  - Binary search on sorted `double[]` for averages.
- **Statistical algorithms** (see `StatisticalAlgorithms` and `StatisticsService`):
  - Mean, median, mode, standard deviation and a simple percentile function.

### Project Structure

- **Models**: `Person`, `Student`, `Subject`, `Grade`, `Course`, `GradeBook`, `GradeLevel` enum.
- **Interfaces**: `Gradeable` and `Sortable` to show polymorphism and neat separation of concerns.
- **Services**: `GradeService`, `StatisticsService`, `SortingService`, `SearchService`, `ReportService`.
- **Utils**: `ArrayUtils`, `InputValidator`, `GradeCalculator`, `FileHandler`, `ConsoleDisplay`.
- **Algorithms**: `SortingAlgorithms`, `SearchAlgorithms`, `StatisticalAlgorithms`.
- **Exceptions**: `InvalidGradeException`, `StudentNotFoundException`, `DuplicateStudentException`.

### Sample Data (7de Laan flavour)

The sample CSV in `resources/sample_students.csv` uses names:

- Vince Meintjies  
- Paula van der Lecq  
- Marko Greyling  
- Aggie Meintjies  
- Rickus Welman  

### How to Build and Run

- **Requirements**: Java 17 and Maven.
- **Build**:

```bash
mvn clean package
```

- **Run**:

```bash
mvn exec:java -Dexec.mainClass="com.gradetracker.Main"
```

You will see a text menu where you can add learners, capture marks, view averages, sort by name and show the grade distribution.

### How to Run Tests

The project uses **JUnit 5** and **AssertJ** for clear, readable tests.

```bash
mvn test
```

Tests live under `src/test/java/com/gradetracker` and cover:

- Array utilities (add, remove, resize, clone).
- Sorting algorithms for different input orders.
- Searching algorithms for found and not-found cases.
- Statistical algorithms for mean, median, mode, standard deviation and percentile.
- Grade conversion around boundary values.
- Key model and service behaviour such as `Student` and `StatisticsService`.

### CSV Format

The CSV format is:

```text
StudentID,Name,Math,Science,English,History
S001,Vince Meintjies,75,82,78,80
...
```

You can edit `resources/sample_students.csv` to add more learners or subjects.  
The `FileHandler` utility will read the file and create `Student` objects with the right arrays of subjects and marks.

### Design Notes

- **Arrays first**: All main numeric work is done directly on arrays to show comfort with low level operations.
- **Complexity awareness**: Each classic algorithm has a short comment with its time and space complexity.
- **Defensive programming**: Marks are always kept between 0 and 100, and custom exceptions handle bad IDs or duplicates.


