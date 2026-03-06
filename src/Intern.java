public class Intern extends Employee{
    public Intern(String name, String employeeID, long salary, String task, boolean isWorking){
        super(name, employeeID, salary, task, isWorking);
    }
    public void attendTraining(String employeeID, Job job) {
        for (int i = 0; i < 100; i++) {
            if (job.employees[i] != null && job.employees[i].getEmployeeID() == employeeID) job.employees[i].setTask("Attending Training");
        }
    }
    public void submitReport(String employeeID, Job job) {
        for (int i = 0; i < 100; i++) {
            if (job.employees[i] != null && job.employees[i].getEmployeeID() == employeeID) job.employees[i].setTask("Submitting Report");
        }
    }
}
