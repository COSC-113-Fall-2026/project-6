import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Student Mental Health Challenges, Support, and Resource Management System starter application");
        System.out.println("Implement the project workflow here.");

        Scanner scanner = new Scanner(System.in);
        SystemManager manager = new SystemManager();

        manager.loadAllFiles();

        
        System.out.print("\nEnter Staff ID (SUP01): ");
        String staffId = scanner.nextLine();
        System.out.print("Enter Password (pass123): ");
        String password = scanner.nextLine();

        if (!staffId.equalsIgnoreCase("SUP01") || !password.equals("pass123")) {
            System.out.println("Invalid login. Program closing.");
            scanner.close();
            return;
        }

        // Main menu
        int choice = 0;
        while (choice != 7) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. View All Students");
            System.out.println("2. Add a Student");
            System.out.println("3. View All Challenges");
            System.out.println("4. Add a Challenge");
            System.out.println("5. View Support Resources");
            System.out.println("6. View or Update Improvement Plans");
            System.out.println("7. Save & Exit");
            System.out.print("Enter choice (1-7): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                scanner.nextLine(); 
                System.out.println("Please enter a number 1-7.");
                continue;
            }

            if (choice == 1) {
                manager.printStudents();
            } else if (choice == 2) {
                addStudentMenu(scanner, manager);
            } else if (choice == 3) {
                manager.printChallenges();
            } else if (choice == 4) {
                addChallengeMenu(scanner, manager);
            } else if (choice == 5) {
                manager.printResources();
            } else if (choice == 6) {
                planMenu(scanner, manager);
            } else if (choice == 7) {
                manager.saveAllFiles();
                System.out.println("All files saved. Goodbye!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    
    public static void addStudentMenu(Scanner scanner, SystemManager manager) throws Exception {
        System.out.print("Enter Student ID (e.g., S104): ");
        String id = scanner.nextLine();
        if (manager.findStudent(id) != null) {
            System.out.println("Error: That Student ID already exists.");
            return;
        }

        System.out.print("First Name: ");
        String first = scanner.nextLine();
        System.out.print("Last Name: ");
        String last = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter 1 for Undergrad or 2 for Grad: ");
        String type = scanner.nextLine();

        StudentProfile newStudent;
        if (type.equals("1")) {
            System.out.print("Class Year (e.g., Freshman): ");
            String year = scanner.nextLine();
            newStudent = new UndergraduateStudent(id, first, last, email, year);
        } else {
            System.out.print("Graduate Program: ");
            String program = scanner.nextLine();
            newStudent = new GraduateStudent(id, first, last, email, program);
        }

        newStudent.grantSupportAccess("SUP01");
        manager.addStudent(newStudent);
        System.out.println("Student saved!");
    }

    
    public static void addChallengeMenu(Scanner scanner, SystemManager manager) throws Exception {
        System.out.print("Enter Challenge ID (e.g., C204): ");
        String cid = scanner.nextLine();
        if (manager.findChallenge(cid) != null) {
            System.out.println("Error: Duplicate Challenge ID.");
            return;
        }

        System.out.print("Enter Student ID: ");
        String sid = scanner.nextLine();
        if (manager.findStudent(sid) == null) {
            System.out.println("Error: Student ID not found.");
            return;
        }

        System.out.print("Enter 1 for Academic or 2 for Wellness: ");
        String type = scanner.nextLine();
        System.out.print("Description: ");
        String desc = scanner.nextLine();
        System.out.print("Severity (Low/Medium/High): ");
        String sev = scanner.nextLine();

        ChallengeRecord record;
        if (type.equals("1")) {
            System.out.print("Course Name (e.g., COSC 113): ");
            String course = scanner.nextLine();
            record = new AcademicChallenge(cid, sid, desc, sev, course);
        } else {
            System.out.print("Category (e.g., Stress, Sleep): ");
            String cat = scanner.nextLine();
            record = new WellnessChallenge(cid, sid, desc, sev, cat);
        }

        manager.addChallenge(record);
        System.out.println("Challenge saved!");
    }

   
    public static void planMenu(Scanner scanner, SystemManager manager) throws Exception {
        manager.printPlans();
        System.out.print("\nDo you want to update a plan? (yes/no): ");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("yes")) {
            System.out.print("Enter Plan ID to update: ");
            String pid = scanner.nextLine();
            ImprovementPlan plan = manager.findPlan(pid);

            if (plan == null) {
                System.out.println("Plan ID not found.");
                return;
            }

            System.out.print("Enter new progress note: ");
            String note = scanner.nextLine();
            plan.updateProgress(note);
            manager.saveAllFiles();
            System.out.println("Plan updated and saved!");
        }
    }
}

   
        
