import java.util.Locale;

/** Demonstrates students, array processing, a course, and validation. */
public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Aruzhan Bekova", "SE-2401", "Software Engineering"),
            new Student("Daniyar Seitkali", "CS-2402", "Computer Science"),
            new Student("Madina Omarova", "IT-2403", "Information Technology"),
            new Student("Timur Akhmetov", "CS-2404", "Computer Science"),
            new Student("Alina Nurlanova", "SE-2405", "Software Engineering"),
            new Student("Yerlan Zhumabek", "CY-2406", "Cybersecurity")
        };
        System.out.println("=== 1. New students ===");
        for (Student s : students) System.out.println(s);

        double[] gpas = {3.85, 3.20, 3.55, 2.90, 3.95, 3.10};
        int[] credits = {60, 75, 52, 90, 48, 30};
        System.out.println("\n=== 2. Updated students ===");
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
            System.out.println(students[i]);
        }
        System.out.println("\n=== 3. Student array processing ===");
        Student top = getTopStudent(students);
        System.out.printf(Locale.US, "Highest GPA student: %s (%.2f)%n", top.getName(), top.getGpa());
        System.out.println("Honors students: " + countHonors(students) + " of " + students.length);
        System.out.println("Total credits earned: " + totalCredits(students));

        Course course = new Course("Object-Oriented Programming", "Dr. Askar Ibraimov", 5);
        for (int i = 0; i < course.getCapacity(); i++) course.addStudent(students[i], i);
        System.out.println("\n=== 4. Course ===");
        System.out.println(course);
        Student best = course.highestCreditStudent();
        System.out.println("Highest-credit student: " + best.getName() + " (" + best.getCredits() + " credits)");
        System.out.printf(Locale.US, "Course average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n=== 5. Error handling ===");
        try { course.addStudent(students[5], 10); } catch (IndexOutOfBoundsException e) { System.out.println("Invalid index: " + e.getMessage()); }
        try { course.addStudent(students[5], 0); } catch (IllegalStateException e) { System.out.println("Occupied slot: " + e.getMessage()); }
        try { course.addStudent(null, 1); } catch (IllegalArgumentException e) { System.out.println("Null student: " + e.getMessage()); }
        try { students[1].updateGPA(5.0); } catch (IllegalArgumentException e) { System.out.println("Invalid GPA: " + e.getMessage()); }
        try { students[2].addCredits(-10); } catch (IllegalArgumentException e) { System.out.println("Negative credits: " + e.getMessage()); }
        try { new Student("", "XX-0000", "Math"); } catch (IllegalArgumentException e) { System.out.println("Empty name: " + e.getMessage()); }
        try { new Course("Databases", "Dr. Smith", 0); } catch (IllegalArgumentException e) { System.out.println("Invalid course size: " + e.getMessage()); }
        System.out.println("After failed operations: " + students[1]);
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        if (arr != null) for (Student s : arr)
            if (s != null && (top == null || s.getGpa() > top.getGpa())) top = s;
        return top;
    }
    public static int countHonors(Student[] arr) {
        int count = 0;
        if (arr != null) for (Student s : arr) if (s != null && s.isHonors()) count++;
        return count;
    }
    public static int totalCredits(Student[] arr) {
        int total = 0;
        if (arr != null) for (Student s : arr) if (s != null) total = Math.addExact(total, s.getCredits());
        return total;
    }
}
