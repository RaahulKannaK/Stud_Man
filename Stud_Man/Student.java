/** A single student. Each setter returns false when the value is invalid. */
class Student {
    private static final double PASS_MARK = 40.0;

    private int id;
    private String fullName;
    private String branch;
    private double score;

    public Student() {
        this.fullName = "";
        this.branch = "";
    }

    public Student(int id, String fullName, String branch, double score) {
        this();
        setId(id);
        setFullName(fullName);
        setBranch(branch);
        setScore(score);
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getBranch() { return branch; }
    public double getScore() { return score; }

    public boolean setId(int value) {
        if (value <= 0) return false;
        id = value;
        return true;
    }

    public boolean setFullName(String value) {
        if (isBlankText(value)) return false;
        fullName = value.trim();
        return true;
    }

    public boolean setBranch(String value) {
        if (isBlankText(value)) return false;
        branch = value.trim();
        return true;
    }

    public boolean setScore(double value) {
        if (Double.isNaN(value) || value < 0 || value > 100) return false;
        score = value;
        return true;
    }

    private boolean isBlankText(String value) {
        return value == null || value.trim().length() == 0;
    }

    public boolean hasPassed() {
        return score >= PASS_MARK;
    }

    public void printProfile() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + fullName);
        System.out.println("Department: " + branch);
        System.out.println("Marks: " + score);
    }

    public String summary() {
        return "Student ID: " + id + " | Name: " + fullName + " | Marks: " + score;
    }
}
