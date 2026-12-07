import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static ArrayList<String> resources = new ArrayList<>();
    static ArrayList<User> accounts = new ArrayList<>();

    public static void main(String[] args) {

 resources.add("University Counseling Center");
 resources.add("Academic Tutoring Center");
 resources.add("Financial Aid Office");
 resources.add("Career Services");
  resources.add("Peer Mentoring Program");



        accounts.add(new Administrator(
            "Demo Admin", "admin", "admin123"
        ));

        accounts.add(new SupportPersonnel(
            "Demo Support", "support", "support123"
        ));

        int choice;

        do {

            System.out.println("");
            System.out.println("     STUDENT SUPPORT SYSTEM");
            System.out.println("");

            System.out.println("1. Student Login / Register");
            System.out.println("2. Administrator Login");
            System.out.println("3. Support Personnel Login");
            System.out.println("4. Exit");

            choice = readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    User studentUser = loginOrRegister("Student");

                    if (studentUser instanceof Student) {
                        studentMenu((Student) studentUser);
                    }
                    break;

                case 2:
                    User adminUser = loginOrRegister("Administrator");

                    if (adminUser instanceof Administrator) {
                        adminMenu((Administrator) adminUser);
                    }
                    break;

                case 3:
                    User supportUser = loginOrRegister("Support Personnel");

                    if (supportUser instanceof SupportPersonnel) {
                        supportMenu((SupportPersonnel) supportUser);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid selection.");
            }

        } while (choice != 4);
    }

    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextInt()) {
                int number = input.nextInt();
                input.nextLine();
                return number;
            }

            System.out.println("Please enter a number.");
            input.nextLine();
        }
    }


    public static User loginOrRegister(String role) {

        System.out.print("\nEnter your name: ");
        String name = input.nextLine();

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (name.trim().isEmpty() ||
            username.trim().isEmpty() ||
            password.isEmpty()) {

            System.out.println("All fields are required.");
            return null;
        }

        for (User user : accounts) {

            if (user.getUsername().equals(username)) {

                if (!user.getRole().equals(role)) {
                    System.out.println("This username belongs to another user type.");
                    return null;
                }

                if (user.login(username, password)) {
                    System.out.println("\nLogin successful!");
                    System.out.println("Welcome, " + user.getName() + "!");
                    return user;
                } else {
                    System.out.println("Incorrect password.");
                    return null;
                }
            }
        }


        if (!role.equals("Student")) {
            System.out.println("Account not found. Contact the administrator.");
            return null;
        }

        User newUser = new Student(name, username, password);

        accounts.add(newUser);

        System.out.println("\nStudent account created successfully!");
        System.out.println("Welcome, " + name + "!");

        return newUser;
    }


    public static void studentMenu(Student student) {

        int choice;

        do {


System.out.println(" ");
            System.out.println("STUDENT MENU");
            System.out.println(" ");

            System.out.println("1. View Personal Profile");
            System.out.println("2. Update Personal Profile");
            System.out.println("3. Document a Challenge");
            System.out.println("4. View My Challenges");
            System.out.println("5. Edit a Challenge");
            System.out.println("6. Delete a Challenge");
            System.out.println("7. Identify Support");
            System.out.println("8. View Support Needs");
            System.out.println("9. Delete Support Request");
            System.out.println("10. Create Improvement Plan");
            System.out.println("11. View Improvement Plans");
            System.out.println("12. Update Improvement Plan");
            System.out.println("13. Delete Improvement Plan");
            System.out.println("14. Manage Privacy Settings");
            System.out.println("15. Logout");

            choice = readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    student.viewProfile();
                    break;

                case 2:
                    student.updateProfile(input);
                    break;

                case 3:
                    student.addChallenge(input);
                    break;

                case 4:
                    student.viewChallenges();
                    break;

                case 5:
                    student.editChallenge(input);
                    break;

                case 6:
                    student.deleteChallenge(input);
                    break;

                case 7:
                    student.identifySupport(input);
                    break;

                case 8:
                    student.viewSupportNeeds();
                    break;

                case 9:
                    student.deleteSupportRequest(input);
                    break;

                case 10:
                    student.createPlan(input);
                    break;

                case 11:
                    student.viewPlans();
                    break;

                case 12:
                    student.updatePlan(input);
                    break;

                case 13:
                    student.deletePlan(input);
                    break;

                case 14:
                    student.manageSharing(input);
                    break;

                case 15:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid selection.");
            }

        } while (choice != 15);
    }


    public static void adminMenu(Administrator admin) {

        int choice;

        do {

            admin.displayMenu();

            System.out.println("1. View User Accounts");
            System.out.println("2. Create Student Account");
            System.out.println("3. Remove User Account");
            System.out.println("4. Add Support Resource");
            System.out.println("5. View Support Resources");
            System.out.println("6. Remove Support Resource");
            System.out.println("7. Logout");

            choice = readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    admin.viewAccounts();
                    break;

                case 2:
                    createStudentAccount();
                    break;

                case 3:
                    removeAccount();
                    break;

                case 4:
                    System.out.print("Enter new resource: ");
                    String resource = input.nextLine();
                    admin.addResource(resource);
                    break;

                case 5:
                    admin.viewResources();
                    break;

                case 6:
                    admin.viewResources();

                    int number = readInt("Enter resource number to remove: ");

                    admin.removeResource(number);
                    break;

                case 7:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid selection.");
            }

        } while (choice != 7);
    }


    public static void createStudentAccount() {

        System.out.println("\nCREATE STUDENT ACCOUNT");

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (name.trim().isEmpty() ||
            username.trim().isEmpty() ||
            password.isEmpty()) {

            System.out.println("All fields are required.");
            return;
        }

        for (User user : accounts) {

            if (user.getUsername().equals(username)) {
                System.out.println("Username already exists.");
                return;
            }
        }

        accounts.add(new Student(name, username, password));

        System.out.println("Student account created successfully!");
    }


    public static void removeAccount() {

        System.out.print("Enter username to remove: ");
        String username = input.nextLine();

        for (int i = 0; i < accounts.size(); i++) {

            User user = accounts.get(i);

            if (user.getUsername().equals(username)
                    && !user.getRole().equals("Administrator")) {

                accounts.remove(i);

                System.out.println("Account removed successfully!");
                return;
            }
        }

        System.out.println("Account not found or cannot be removed.");
    }


    public static void supportMenu(SupportPersonnel support) {

        int choice;

        do {

            support.displayMenu();

            System.out.println("1. View Shared Student Information");
            System.out.println("2. View University Resources");
            System.out.println("3. Record Follow-Up Support");
            System.out.println("4. View Follow-Up Records");
            System.out.println("5. Logout");

            choice = readInt("Choose an option: ");

            switch (choice) {

                case 1:

                    boolean found = false;

                    for (User user : accounts) {

                        if (user instanceof Student) {

                            Student student = (Student) user;

                            if (student.hasSharedInformation()) {
                                student.displaySharedInformation();
                                found = true;
                            }
                        }
                    }

                    if (!found) {
                        System.out.println(
                            "No shared information."
                        );
                    }

                    break;

                case 2:

                    System.out.println("\nAVAILABLE UNIVERSITY RESOURCES:");

                    for (String resource : resources) {
                        System.out.println("- " + resource);
                    }

                    break;

                case 3:

                    System.out.print("Enter student username: ");
                    String username = input.nextLine();

                    Student selected = null;

                    for (User user : accounts) {

                        if (user instanceof Student &&
                            user.getUsername().equals(username)) {

                            selected = (Student) user;
                            break;
                        }
                    }

                    if (selected != null &&
                        selected.hasSharedInformation()) {

                        System.out.print("Enter follow-up support: ");
                        String followUp = input.nextLine();

                        support.recordFollowUp(username, followUp);

                    } else {
                        System.out.println(
                            "Student not found or has not shared information."
                        );
                    }

                    break;

                case 4:
                    support.viewFollowUps();
                    break;

                case 5:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid selection.");
            }

        } while (choice != 5);
    }
}
