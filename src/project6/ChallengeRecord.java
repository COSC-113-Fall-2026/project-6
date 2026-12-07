public abstract class ChallengeRecord {
    private String challengeId;
    private String studentId;
    private String description;
    private String severity;

    public ChallengeRecord(String challengeId, String studentId, String description, String severity) {
        this.challengeId = challengeId;
        this.studentId = studentId;
        this.description = description;
        this.severity = severity;
    }

    public String getChallengeId() { return challengeId; }
    public String getStudentId() { return studentId; }
    public String getDescription() { return description; }
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public abstract String getChallengeType();
    public abstract String toFileString();

    @Override
    public String toString() {
        return challengeId + " [" + getChallengeType() + "] Student: " + studentId
                + " | " + description + " (Severity: " + severity + ")";
    }
}

