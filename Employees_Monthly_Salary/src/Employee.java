public abstract class Employee {
    protected String id;
    protected String name;
    protected String position;
    protected int mandatoryDailyHours;
    protected int completedMandatoryHours = 0;
    protected int uncompletedMandatoryHours = 0;
    protected int overtimeHours = 0;

    public Employee(String id, String name, String position, int mandatoryDailyHours) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.mandatoryDailyHours = mandatoryDailyHours;
    }

    public abstract int calculateSalary();
    public abstract int calculateBase();
    public abstract int calculateOvertimePay();
    public abstract int calculateLoss();
}
