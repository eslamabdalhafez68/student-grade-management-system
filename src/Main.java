import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numStudents = 5;
        int numSubjects = 3;

        String[] studentNames = new String[numStudents];
        double[][] grades = new double[numStudents][numSubjects];

        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter name for student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine();

            for (int j = 0; j < numSubjects; j++) {
                double grade;

                while (true) {
                    System.out.print("Enter grade for Subject " + (j + 1) + " (0 - 100): ");
                    grade = scanner.nextDouble();

                    if (grade >= 0 && grade <= 100) {
                        grades[i][j] = grade;
                        break;
                    } else {
                        System.out.println("Invalid grade.");
                    }
                }
            }

            scanner.nextLine();
        }

        int choice;
        do {
            System.out.println(" Main Menu ");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students.");
            System.out.println("5. Show Subject Averages & Highest Grades.");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    showAllNames(studentNames);
                    break;
                case 2:
                    showAllGrades(studentNames, grades);
                    break;
                case 3:
                    searchStudent(scanner, studentNames, grades);
                    break;
                case 4:
                    countPassedStudents(studentNames, grades);
                    break;
                case 5:
                    showSubjectStats(grades);
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);


    }


    public static void showAllNames(String[] names) {
        System.out.println("All Students");
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ". " + names[i]);
        }
    }


    public static void showAllGrades(String[] names, double[][] grades) {
        System.out.println(" All Students Grades ");
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + " -> ");
            for (int j = 0; j < grades[i].length; j++) {
                double g = grades[i][j];
                char letter = getLetterGrade(g);
                System.out.print("Sub " + (j + 1) + ": " + g + " (" + letter + ")  ");
            }
            System.out.println();
        }
    }


    public static void searchStudent(Scanner scanner, String[] names, double[][] grades) {
        System.out.print("Enter student name to search: ");
        String searchName = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(searchName.trim())) {
                System.out.println("Student Found: " + names[i]);
                for (int j = 0; j < grades[i].length; j++) {
                    double g = grades[i][j];
                    System.out.println("  Subject " + (j + 1) + ": " + g + " (" + getLetterGrade(g) + ")");
                }
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }


    public static void countPassedStudents(String[] names, double[][] grades) {
        int passedCount = 0;

        for (int i = 0; i < names.length; i++) {
            boolean passedAll = true;
            for (int j = 0; j < grades[i].length; j++ ) {
                if (grades[i][j] < 50) {
                    passedAll = false;
                    break;
                }
            }
            if (passedAll) {
                passedCount++;
            }
        }

        System.out.println("Total Passed Students: " + passedCount + " out of " + names.length);
    }


    public static void showSubjectStats(double[][] grades) {
        System.out.println(" Subject Statistics ---");
        int numStudents = grades.length;
        int numSubjects = grades[0].length;

        for (int j = 0; j < numSubjects; j++) {
            double sum = 0;
            double highest = grades[0][j];

            for (int i = 0; i < numStudents; i++) {
                sum += grades[i][j];
                if (grades[i][j] > highest) {
                    highest = grades[i][j];
                }
            }

            double average = sum / numStudents;
            System.out.printf("Subject %d -> Average: %.2f | Highest Grade: %.2f\n", (j + 1), average, highest);
        }
    }


    public static char getLetterGrade(double grade) {
        if (grade >= 85) {
            return 'A';
        } else if (grade >= 75) {
            return 'B';
        } else if (grade >= 65) {
            return 'C';
        } else if (grade >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
