import java.util.Locale;

/** A course containing a fixed-size array of student references. */
public class Course {
    private String courseName;
    private String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = requireText(courseName, "Course name");
        this.instructor = requireText(instructor, "Instructor");
        if (size <= 0) throw new IllegalArgumentException("Course size must be positive");
        students = new Student[size];
    }

    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }
    public void setCourseName(String name) { courseName = requireText(name, "Course name"); }
    public void setInstructor(String instructor) { this.instructor = requireText(instructor, "Instructor"); }
    public Student[] getStudents() { return students.clone(); }
    public int getCapacity() { return students.length; }
    public int getEnrolledCount() {
        int count = 0;
        for (Student student : students) if (student != null) count++;
        return count;
    }

    public void addStudent(Student s, int index) {
        if (s == null) throw new IllegalArgumentException("Student must not be null");
        if (index < 0 || index >= students.length) throw new IndexOutOfBoundsException("Invalid index: " + index);
        if (students[index] != null) throw new IllegalStateException("Slot " + index + " is already occupied");
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) if (s != null) { sum += s.getGpa(); count++; }
        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students)
            if (s != null && (best == null || s.getCredits() > best.getCredits())) best = s;
        return best;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder(String.format(Locale.US,
                "Course{name='%s', instructor='%s', enrolled=%d/%d, averageGPA=%.2f}",
                courseName, instructor, getEnrolledCount(), students.length, courseAverageGPA()));
        for (int i = 0; i < students.length; i++)
            result.append(System.lineSeparator()).append("  [").append(i).append("] ")
                    .append(students[i] == null ? "(empty)" : students[i]);
        return result.toString();
    }

    private static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(label + " must not be empty");
        return value.trim();
    }
}
