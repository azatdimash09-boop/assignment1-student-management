import java.util.Locale;

/** A student whose academic data is changed through validated methods. */
public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = requireText(name, "Name");
        this.id = requireText(id, "ID");
        this.major = requireText(major, "Major");
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }
    public int getCredits() { return credits; }
    public void setName(String name) { this.name = requireText(name, "Name"); }
    public void setId(String id) { this.id = requireText(id, "ID"); }
    public void setMajor(String major) { this.major = requireText(major, "Major"); }

    public void setGpa(double gpa) {
        if (Double.isNaN(gpa) || gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) throw new IllegalArgumentException("Credits cannot be negative");
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c <= 0) throw new IllegalArgumentException("Credits to add must be positive");
        if (c > Integer.MAX_VALUE - credits) throw new ArithmeticException("Credits overflow");
        credits += c;
    }

    public void updateGPA(double newGPA) { setGpa(newGPA); }
    public boolean isHonors() { return gpa >= 3.5; }

    @Override
    public String toString() {
        return String.format(Locale.US, "Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d, honors=%s}",
                name, id, major, gpa, credits, isHonors() ? "yes" : "no");
    }

    private static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(label + " must not be empty");
        return value.trim();
    }
}
