public class Employee {
    private String name;
    private String employeeID;
    private long salary;
    private String task;
    boolean isWorking;
    public Employee(String name, String employeeID, long salary, String task, boolean isWorking) {
        this.name = name;
        this.employeeID = employeeID;
        this.salary = salary;
        this.task = task;
        this.isWorking = isWorking;
    }
    public void displayInfo() {
        System.out.println("Name: " + name + "\nEmployee ID: " + employeeID + "\nSalary: " + salary);
    }
    public String getEmployeeID() {
        return employeeID;
    }
    public String getName() {
        return name;
    }
    public String getTask() {
        return task;
    }
    public long getSalary() {
        return salary;
    }
    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setSalary(long salary) {
        this.salary = salary;
    }
    public void setTask(String task) {
        this.task = task;
    }
}
class Job {
    Employee [] employees = new Employee[100];
}