public class Developer extends Employee {
    public Developer(String name, String employeeID, long salary, String task, boolean isWorking) {
        super(name, employeeID, salary, task, isWorking);
    }
    public void writeCode(String employeeID, Job job) {
        for (int i = 0; i < 100; i++) {
            if (job.employees[i] != null && job.employees[i].getEmployeeID() == employeeID) job.employees[i].setTask("Writing code");
        }
    }
    public void fixBug(String employeeID, Job job) {
        for (int i = 0; i < 100; i++) {
            if (job.employees[i] != null && job.employees[i].getEmployeeID() == employeeID) job.employees[i].setTask("Fixing Bug");
        }
    }
}
