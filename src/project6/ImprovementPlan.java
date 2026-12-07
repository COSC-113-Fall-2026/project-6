public abstract class ImprovementPlan {
    private String planId;
    private String studentId;
    private String challengeId;
    private String resourceId;
    private String progressNote;

    public ImprovementPlan(String planId, String studentId, String challengeId, String resourceId, String progressNote) {
        this.planId = planId;
        this.studentId = studentId;
        this.challengeId = challengeId;
        this.resourceId = resourceId;
        this.progressNote = progressNote;
    }

    public String getPlanId() { return planId; }
    public String getStudentId() { return studentId; }
    public String getChallengeId() { return challengeId; }
    public String getResourceId() { return resourceId; }
    public String getProgressNote() { return progressNote; }
    protected void setProgressNote(String progressNote) { this.progressNote = progressNote; }

    public abstract void updateProgress(String progressNote);
    public abstract String toFileString();
}
