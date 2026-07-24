import java.util.Scanner;


class Student {
    private int id;
    private String name;
    private double[] grades;

    public Student(int id, String name, double subject1, double subject2) {
        this.id = id;
        this.name = name;
        this.grades = new double[2];
        this.grades[0] = subject1;
        this.grades[1] = subject2;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double[] getGrades() {
        return grades;
    }

    // Final grade = average of the two subject grades
    public double getFinalGrade() {
        return (grades[0] + grades[1]) / 2.0;
    }

    // Determine status based on the final grade
    public String getStatus() {
        double finalGrade = getFinalGrade();
        if (finalGrade >= 90) {
            return "Excellent";
        } else if (finalGrade >= 75) {
            return "Very Good";
        } else if (finalGrade >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public boolean isPassed() {
        return getFinalGrade() >= 60;
    }

    // Display this student's own information (keeps display logic inside Student)
    public void display() {
        System.out.printf("ID: %-5d Name: %-15s Subject1: %-6.2f Subject2: %-6.2f Final: %-6.2f Status: %s%n",
                id, name, grades[0], grades[1], getFinalGrade(), getStatus());
    }
}


public class Main {

    private Student[] students;
    private int n;
    private Scanner scanner;

    public Main(Scanner scanner) {
        this.scanner = scanner;
    }

    // Reads a valid integer for number of students
    private int readStudentCount() {
        int value;
        while (true) {
            System.out.print("Enter number of students: ");
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value > 0) {
                    break;
                } else {
                    System.out.println("Please enter a number greater than 0.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next(); // discard invalid token
            }
        }
        return value;
    }

    // Reads a grade and validates it is between 0 and 100
    private double readGrade(String prompt) {
        double grade;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                grade = scanner.nextDouble();
                if (grade >= 0 && grade <= 100) {
                    break;
                } else {
                    System.out.println("Grade must be between 0 and 100. Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric grade.");
                scanner.next();
            }
        }
        return grade;
    }

    // Reads an integer ID
    private int readId(String prompt) {
        int id;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                id = scanner.nextInt();
                break;
            } else {
                System.out.println("Invalid input. Please enter a valid integer ID.");
                scanner.next();
            }
        }
        return id;
    }

    // Populates the students array with data entered by the user
    public void readAllStudents() {
        n = readStudentCount();
        students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Enter details for Student #" + (i + 1) + " ---");
            int id = readId("Enter Student ID: ");
            System.out.print("Enter Student Name: ");
            String name = scanner.next();
            double subject1 = readGrade("Enter Subject 1 grade (0-100): ");
            double subject2 = readGrade("Enter Subject 2 grade (0-100): ");
            students[i] = new Student(id, name, subject1, subject2);
        }
    }

    public void displayStudents() {
        if (n == 0) {
            System.out.println("No students to display.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (int i = 0; i < n; i++) {
            students[i].display();
        }
    }

    public void calculateAverageGrade() {
        if (n == 0) {
            System.out.println("No students available.");
            return;
        }
        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += students[i].getFinalGrade();
        }
        double average = sum / n;
        System.out.printf("Class Average Grade: %.2f%n", average);
    }

    public void findHighestGrade() {
        if (n == 0) {
            System.out.println("No students available.");
            return;
        }
        Student topStudent = students[0];
        for (int i = 1; i < n; i++) {
            if (students[i].getFinalGrade() > topStudent.getFinalGrade()) {
                topStudent = students[i];
            }
        }
        System.out.println("Student with the highest grade:");
        topStudent.display();
    }

    public void searchStudentById() {
        if (n == 0) {
            System.out.println("No students available.");
            return;
        }
        int searchId = readId("Enter ID to search: ");
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (students[i].getId() == searchId) {
                students[i].display();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // Bonus: count passed and failed students
    public void countPassFail() {
        if (n == 0) {
            System.out.println("No students available.");
            return;
        }
        int passed = 0, failed = 0;
        for (int i = 0; i < n; i++) {
            if (students[i].isPassed()) {
                passed++;
            } else {
                failed++;
            }
        }
        System.out.println("Passed students: " + passed);
        System.out.println("Failed students: " + failed);
    }

    // Bonus: sort students by final grade (descending) using simple bubble sort
    public void sortStudentsByGrade() {
        if (n == 0) {
            System.out.println("No students available.");
            return;
        }
        Student[] sorted = students.clone();
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                if (sorted[j].getFinalGrade() < sorted[j + 1].getFinalGrade()) {
                    Student temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        System.out.println("\n--- Students Sorted by Final Grade (High to Low) ---");
        for (Student s : sorted) {
            s.display();
        }
    }

    private void printMenu() {
        System.out.println("\n===== Main Menu =====");
        System.out.println("1. Display Students");
        System.out.println("2. Calculate Average Grade");
        System.out.println("3. Find Highest Grade");
        System.out.println("4. Search Student by ID");
        System.out.println("5. Count Passed/Failed Students (Bonus)");
        System.out.println("6. Sort Students by Grade (Bonus)");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    public void run() {
        readAllStudents();

        boolean running = true;
        while (running) {
            printMenu();
            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid choice. Please enter a number.");
                scanner.next();
                continue;
            }

            switch (choice) {
                case 1:
                    displayStudents();
                    break;
                case 2:
                    calculateAverageGrade();
                    break;
                case 3:
                    findHighestGrade();
                    break;
                case 4:
                    searchStudentById();
                    break;
                case 5:
                    countPassFail();
                    break;
                case 6:
                    sortStudentsByGrade();
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a valid menu number.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Main system = new Main(scanner);
        system.run();
        scanner.close();
    }
}