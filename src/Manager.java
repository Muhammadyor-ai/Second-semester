public class Manager extends Employee{
    public Manager(String name, String employeeID, long salary, String task, boolean isWorking) {
        super(name, employeeID, salary, task, isWorking);
    }
    public void assignTask(String employeeID, Job job, String task) {
        for (int i = 0; i < 100; i++) {
            if (job.employees[i] != null && job.employees[i].getEmployeeID() == employeeID) job.employees[i].setTask(task);
        }
    }
    public void approveLeave(String employeeID, Job job) {
        for (int i = 0; i < 100; i++) {
            if (job.employees[i] != null && job.employees[i].getEmployeeID() == employeeID) job.employees[i].isWorking = false;
        }
    }
}
