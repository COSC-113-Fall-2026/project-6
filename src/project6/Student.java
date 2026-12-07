import java.util.ArrayList;
import java.util.Scanner;

public class Student extends User {

    private String major;
    private String year;

    private ArrayList<Challenge> challenges;
    private ArrayList<SupportNeed> supportNeeds;
    private ArrayList<ImprovementPlan> plans;

    public Student(String name, String username, String password) {
        super(name, username, password);

        major = "Not provided";
        year = "Not provided";

        challenges = new ArrayList<>();
        supportNeeds = new ArrayList<>();
        plans = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Student";
    }


    public void updateProfile(Scanner input) {

        System.out.print("Enter your updated name: ");
        setName(input.nextLine());

        System.out.print("Enter your major: ");
        major = input.nextLine();

        System.out.print("Enter your academic year: ");
        year = input.nextLine();

        System.out.println("Profile updated successfully!");
    }

    public void viewProfile() {

        System.out.println("\nMY PERSONAL PROFILE");
        System.out.println("Name: " + getName());
        System.out.println("Username: " + getUsername());
        System.out.println("Major: " + major);
        System.out.println("Academic Year: " + year);
    }


    public void addChallenge(Scanner input) {

        System.out.println("\nDOCUMENT A PERSONAL CHALLENGE");

        System.out.print("Challenge title: ");
        String title = input.nextLine();

        System.out.print("Describe your challenge: ");
        String description = input.nextLine();

        System.out.print("What factors contribute to this challenge? ");
        String factors = input.nextLine();

        System.out.print("How does it affect your academic or personal life? ");
        String effects = input.nextLine();

        System.out.print("What actions have you already taken? ");
        String actions = input.nextLine();

        challenges.add(new Challenge(
            title, description, factors, effects, actions
        ));

        System.out.println("Challenge saved successfully!");
    }

    public void viewChallenges() {

        System.out.println("\nMY PERSONAL CHALLENGES");

        if (challenges.isEmpty()) {
            System.out.println("No challenges documented.");
            return;
        }

        for (int i = 0; i < challenges.size(); i++) {

            Challenge c = challenges.get(i);

            System.out.println("\nChallenge " + (i + 1));
            System.out.println("Title: " + c.title);
            System.out.println("Description: " + c.description);
            System.out.println("Factors: " + c.factors);
            System.out.println("Effects: " + c.effects);
            System.out.println("Actions Taken: " + c.actions);
            System.out.println("Shared: " + c.shared);
        }
    }

    public void editChallenge(Scanner input) {

        viewChallenges();

        if (challenges.isEmpty()) return;

        System.out.print("Enter challenge number to edit: ");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > challenges.size()) {
            System.out.println("Invalid challenge number.");
            return;
        }

        Challenge c = challenges.get(number - 1);

        System.out.print("New title: ");
        c.title = input.nextLine();

        System.out.print("New description: ");
        c.description = input.nextLine();

        System.out.print("New contributing factors: ");
        c.factors = input.nextLine();

        System.out.print("New effects: ");
        c.effects = input.nextLine();

        System.out.print("New actions taken: ");
        c.actions = input.nextLine();

        System.out.println("Challenge updated!");
    }

    public void deleteChallenge(Scanner input) {

        viewChallenges();

        if (challenges.isEmpty()) return;

        System.out.print("Enter challenge number to delete: ");
        int number = input.nextInt();
        input.nextLine();

        if (number >= 1 && number <= challenges.size()) {
            challenges.remove(number - 1);
            System.out.println("Challenge deleted.");
        } else {
            System.out.println("Invalid challenge number.");
        }
    }



    public void identifySupport(Scanner input) {

        System.out.println("\nIDENTIFY AVAILABLE SUPPORT");

        System.out.print("Who could provide assistance? ");
        String person = input.nextLine();

        System.out.print("What type of assistance do you need? ");
        String assistance = input.nextLine();

        System.out.print("How could this support help you? ");
        String benefit = input.nextLine();

        System.out.print("Do existing university resources meet your needs? ");
        String resources = input.nextLine();

        System.out.print("What additional resources would you like? ");
        String additional = input.nextLine();

        supportNeeds.add(new SupportNeed(
            person, assistance, benefit, resources, additional
        ));

        System.out.println("Support information saved!");
    }

    public void viewSupportNeeds() {

        System.out.println("\nMY SUPPORT IDENTIFICATION");

        if (supportNeeds.isEmpty()) {
            System.out.println("No support information entered.");
            return;
        }

        for (int i = 0; i < supportNeeds.size(); i++) {

            SupportNeed s = supportNeeds.get(i);

            System.out.println("\nSupport Request " + (i + 1));
            System.out.println("Person or Group: " + s.person);
            System.out.println("Assistance: " + s.assistance);
            System.out.println("How It Helps: " + s.benefit);
            System.out.println("Existing Resources: " + s.resources);
            System.out.println("Additional Resources: " + s.additional);
            System.out.println("Shared: " + s.shared);
        }
    }

    public void deleteSupportRequest(Scanner input) {

        viewSupportNeeds();

        if (supportNeeds.isEmpty()) return;

        System.out.print("Enter support request number to delete: ");
        int number = input.nextInt();
        input.nextLine();

        if (number >= 1 && number <= supportNeeds.size()) {
            supportNeeds.remove(number - 1);
            System.out.println("Support request deleted!");
        } else {
            System.out.println("Invalid request number.");
        }
    }

  

    public void createPlan(Scanner input) {

        System.out.println("\nCREATE AN IMPROVEMENT PLAN");

        System.out.print("Enter your goal: ");
        String goal = input.nextLine();

        System.out.print("Enter strategies to achieve your goal: ");
        String strategy = input.nextLine();

        plans.add(new ImprovementPlan(goal, strategy));

        System.out.println("Improvement plan created!");
    }

    public void viewPlans() {

        System.out.println("\nMY IMPROVEMENT PLANS");

        if (plans.isEmpty()) {
            System.out.println("No improvement plans created.");
            return;
        }

        for (int i = 0; i < plans.size(); i++) {

            ImprovementPlan p = plans.get(i);

            System.out.println("\nPlan " + (i + 1));
            System.out.println("Goal: " + p.goal);
            System.out.println("Strategies: " + p.strategy);
            System.out.println("Progress: " + p.progress);
        }
    }

    public void updatePlan(Scanner input) {

        viewPlans();

        if (plans.isEmpty()) return;

        System.out.print("Enter plan number to update: ");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > plans.size()) {
            System.out.println("Invalid plan number.");
            return;
        }

        ImprovementPlan p = plans.get(number - 1);

        System.out.print("Enter updated goal: ");
        p.goal = input.nextLine();

        System.out.print("Enter updated strategies: ");
        p.strategy = input.nextLine();

        System.out.print("Describe your current progress: ");
        p.progress = input.nextLine();

        System.out.println("Improvement plan updated!");
    }

    public void deletePlan(Scanner input) {

        viewPlans();

        if (plans.isEmpty()) return;

        System.out.print("Enter plan number to delete: ");
        int number = input.nextInt();
        input.nextLine();

        if (number >= 1 && number <= plans.size()) {
            plans.remove(number - 1);
            System.out.println("Improvement plan deleted.");
        } else {
            System.out.println("Invalid plan number.");
        }
    }



    public void manageSharing(Scanner input) {

        System.out.println("\nSHARING AND PRIVACY SETTINGS");
        System.out.println("1. Manage Challenge Sharing");
        System.out.println("2. Manage Support Request Sharing");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {

            viewChallenges();

            if (challenges.isEmpty()) return;

            System.out.print("Enter challenge number: ");
            int number = input.nextInt();
            input.nextLine();

            if (number >= 1 && number <= challenges.size()) {

                Challenge c = challenges.get(number - 1);
                c.shared = !c.shared;

                System.out.println("Sharing is now: " + c.shared);
            }

        } else if (choice == 2) {

            viewSupportNeeds();

            if (supportNeeds.isEmpty()) return;

            System.out.print("Enter support request number: ");
            int number = input.nextInt();
            input.nextLine();

            if (number >= 1 && number <= supportNeeds.size()) {

                SupportNeed s = supportNeeds.get(number - 1);
                s.shared = !s.shared;

                System.out.println("Sharing is now: " + s.shared);
            }

        } else {
            System.out.println("Invalid selection.");
        }
    }



    public boolean hasSharedInformation() {

        for (Challenge c : challenges) {
            if (c.shared) return true;
        }

        for (SupportNeed s : supportNeeds) {
            if (s.shared) return true;
        }

        return false;
    }

    public void displaySharedInformation() {

        System.out.println("\nShared information from: " + getName());

        boolean found = false;

        for (Challenge c : challenges) {

            if (c.shared) {

                found = true;

                System.out.println("\nChallenge: " + c.title);
                System.out.println("Description: " + c.description);
                System.out.println("Factors: " + c.factors);
                System.out.println("Effects: " + c.effects);
                System.out.println("Actions: " + c.actions);
            }
        }

        for (SupportNeed s : supportNeeds) {

            if (s.shared) {

                found = true;

                System.out.println("\nRequested Support: " + s.person);
                System.out.println("Assistance: " + s.assistance);
                System.out.println("Benefit: " + s.benefit);
                System.out.println("Existing Resources: " + s.resources);
                System.out.println("Additional Resources: " + s.additional);
            }
        }

        if (!found) {
            System.out.println("No information has been shared.");
        }
    }

   

    private static class Challenge {

        String title;
        String description;
        String factors;
        String effects;
        String actions;
        boolean shared = false;

        Challenge(String title, String description,
                  String factors, String effects, String actions) {

            this.title = title;
            this.description = description;
            this.factors = factors;
            this.effects = effects;
            this.actions = actions;
        }
    }

    private static class SupportNeed {

        String person;
        String assistance;
        String benefit;
        String resources;
        String additional;
        boolean shared = false;

        SupportNeed(String person, String assistance,
                    String benefit, String resources, String additional) {

            this.person = person;
            this.assistance = assistance;
            this.benefit = benefit;
            this.resources = resources;
            this.additional = additional;
        }
    }

    private static class ImprovementPlan {

        String goal;
        String strategy;
        String progress = "Not started";

        ImprovementPlan(String goal, String strategy) {
            this.goal = goal;
            this.strategy = strategy;
        }
    }
}
