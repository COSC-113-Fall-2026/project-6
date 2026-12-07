import java.util.ArrayList;

public class SupportPersonnel extends User {

    private ArrayList<String> followUps;

    public SupportPersonnel(String name, String username, String password) {
        super(name, username, password);

        followUps = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Support Personnel";
    }

    public void provideGuidance(String guidance) {
        System.out.println("\nSupport Information: " + guidance);
    }

    public void recordFollowUp(String studentUsername, String followUp) {

        followUps.add(
            "Student: " + studentUsername +
            " | Follow-up: " + followUp
        );

        System.out.println("Follow-up support recorded!");
    }

    public void viewFollowUps() {

        System.out.println("\nFOLLOW-UP SUPPORT RECORDS");

        if (followUps.isEmpty()) {
            System.out.println("No follow-up records available.");
        } else {
            for (String followUp : followUps) {
                System.out.println(followUp);
            }
        }
    }

    @Override
    public void displayMenu() {
        System.out.println("\nSUPPORT PERSONNEL MENU");
    }
}
