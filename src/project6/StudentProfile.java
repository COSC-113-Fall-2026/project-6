public abstract class StudentProfile {
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private ChallengeRecord[] challenges;
    private String[] supportUsers;

    public StudentProfile(String studentId, String firstName, String lastName, String email) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;

        challenges = new ChallengeRecord[5];
        supportUsers = new String[5];
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public ChallengeRecord[] getChallenges() {
        return challenges;
    }

    public String[] getSupportUsers() {
        return supportUsers;
    }

    protected boolean insertChallenge(ChallengeRecord challenge) {
        for (int i = 0; i < challenges.length; i++) {
            if (challenges[i] == null) {
                challenges[i] = challenge;
                return true;
            }
        }
        return false;
    }

    protected boolean insertSupportUser(String supportUserId) {
        // Avoid adding the same support user twice.
        for (int i = 0; i < supportUsers.length; i++) {
            if (supportUserId.equals(supportUsers[i])) {
                return false;
            }
        }

        // Add the user to the first available slot.
        for (int i = 0; i < supportUsers.length; i++) {
            if (supportUsers[i] == null) {
                supportUsers[i] = supportUserId;
                return true;
            }
        }
        return false;
    }

    public abstract void addChallenge(ChallengeRecord challenge);

    public abstract void grantSupportAccess(String supportUserId);

    public abstract String toFileString();
}
