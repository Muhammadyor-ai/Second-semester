public class StepCounter {
    static int totalStepsAllUsers;
    private int individualSteps;
    public void walk(int steps) {
        this.totalStepsAllUsers += steps;
        this.individualSteps += steps;
    }
    public static void resetGlobalSteps() {
        totalStepsAllUsers = 0;
    }
    public static int getTotalStepsAllUsers() {
        return totalStepsAllUsers;
    }
    public int getIndividualSteps() {
        return individualSteps;
    }
}
