import java.util.Scanner;

public class StudentEmailApp {

    // Student class
    static class Student {
        private String firstName;
        private String lastName;
        private String studentNumber;
        private String email;

        // Constructor
        public Student(String firstName, String lastName, String studentNumber) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.studentNumber = studentNumber;
            this.email = generateEmail();
        }

        // Generate student email
        private String generateEmail() {
            return firstName.toLowerCase() + "." +
                   lastName.toLowerCase() +
                   "@student.edu";
        }

        // Display student information
        public void displayStudent() {
            System.out.println("\n===== STUDENT INFORMATION =====");
            System.out.println("First Name: " + firstName);
            System.out.println("Last Name: " + lastName);
            System.out.println("Student Number: " + studentNumber);
            System.out.println("Email Address: " + email);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     STUDENT EMAIL APPLICATION");
        System.out.println("================================");

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter student number: ");
        String studentNumber = scanner.nextLine();

        if (firstName.isEmpty() || lastName.isEmpty() || studentNumber.isEmpty()) {
            System.out.println("\nError: All fields are required.");
        } else {
            Student student = new Student(firstName, lastName, studentNumber);

            student.displayStudent();

            System.out.println("\nStudent email created successfully!");
        }

        scanner.close();
    }
}
