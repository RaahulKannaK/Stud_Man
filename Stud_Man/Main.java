import java.util.Scanner;

/** Console app. Topper rule: ONE topper is shown (the first one added, if tied). */
public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final Student[] records = new Student[100];
    private static int total = 0;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            String option = ask("Enter choice: ");
            if (option.equals("1")) {
                register();
            } else if (option.equals("2")) {
                listStudents();
            } else if (option.equals("3")) {
                lookUp();
            } else if (option.equals("4")) {
                changeMarks();
            } else if (option.equals("5")) {
                showTopper();
            } else if (option.equals("6")) {
                listPassed();
            } else if (option.equals("7")) {
                running = false;
            } else {
                System.out.println("Invalid choice. Enter 1 to 7.");
            }
        }
        System.out.println("Exiting Student Record Management System.");
        System.out.println("Thank you!");
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        String[] items = {"Add Student", "Display All Students", "Search Student",
                "Update Marks", "Find Topper", "Display Passed Students", "Exit"};
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }

    // Each field is asked again until the setter accepts it
    private static void register() {
        if (total == records.length) {
            System.out.println("Record list is full (100 students).");
            return;
        }
        Student student = new Student(); // no-argument constructor

        while (true) {
            int id = toId(ask("Enter Student ID: "));
            if (indexOf(id) >= 0) {
                System.out.println("That ID is already taken.");
            } else if (student.setId(id)) {
                break;
            } else {
                System.out.println("ID must be a positive whole number.");
            }
        }
        while (!student.setFullName(ask("Enter Student Name: "))) {
            System.out.println("Name cannot be blank.");
        }
        while (!student.setBranch(ask("Enter Department: "))) {
            System.out.println("Department cannot be blank.");
        }
        while (!student.setScore(toMarks(ask("Enter Marks: ")))) {
            System.out.println("Marks must be a number from 0 to 100.");
        }

        records[total++] = student;
        System.out.println("Student added successfully.");
    }

    private static void listStudents() {
        if (total == 0) {
            System.out.println("No records to display.");
            return;
        }
        System.out.println("===== STUDENT DETAILS =====");
        System.out.println("ID\tName\tDepartment\tMarks");
        for (int i = 0; i < total; i++) {
            Student s = records[i];
            System.out.println(s.getId() + "\t" + s.getFullName() + "\t"
                    + s.getBranch() + "\t\t" + s.getScore());
        }
    }

    private static void lookUp() {
        int pos = indexOf(toId(ask("Enter Student ID: ")));
        if (pos < 0) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Student found:");
        records[pos].printProfile();
        System.out.println("Result: " + (records[pos].hasPassed() ? "Passed" : "Failed"));
    }

    private static void changeMarks() {
        int pos = indexOf(toId(ask("Enter Student ID: ")));
        if (pos < 0) {
            System.out.println("Student not found.");
            return;
        }
        if (records[pos].setScore(toMarks(ask("Enter New Marks: ")))) {
            System.out.println("Marks updated successfully.");
            System.out.println("Updated Marks: " + records[pos].getScore());
        } else {
            System.out.println("Invalid marks. Enter a number from 0 to 100.");
        }
    }

    private static void showTopper() {
        if (total == 0) {
            System.out.println("No records to display.");
            return;
        }
        Student best = records[0];
        for (int i = 1; i < total; i++) {
            if (records[i].getScore() > best.getScore()) {
                best = records[i];
            }
        }
        System.out.println("===== TOPPER DETAILS =====");
        best.printProfile();
    }

    private static void listPassed() {
        System.out.println("===== PASSED STUDENTS =====");
        int passed = 0;
        for (int i = 0; i < total; i++) {
            if (records[i].hasPassed()) {
                System.out.println(records[i].summary());
                passed++;
            }
        }
        if (passed == 0) {
            System.out.println("No students have passed.");
        }
    }

    private static int indexOf(int id) {
        for (int i = 0; i < total; i++) {
            if (records[i].getId() == id) return i;
        }
        return -1;
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        if (!INPUT.hasNextLine()) { // input stream closed
            System.out.println();
            System.exit(0);
        }
        return INPUT.nextLine().trim();
    }

    // Returns -1 for text that is not a whole number
    private static int toId(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Returns -1 for text that is not a number
    private static double toMarks(String text) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
