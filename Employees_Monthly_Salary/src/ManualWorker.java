public class ManualWorker extends Employee {
    public final int hourlyWage;
    public final double overtimeAllowance;

    public ManualWorker(String id, String name, int hours, int hourlyWage, double overtimeAllowance) {
        super(id, name, "manual", hours);
        this.hourlyWage = hourlyWage;
        this.overtimeAllowance = overtimeAllowance;
    }

    @Override
    public int calculateSalary() {
        return (completedMandatoryHours * hourlyWage)
                + (int)Math.round(overtimeHours * hourlyWage * (1 + overtimeAllowance));
    }

    @Override
    public int calculateBase() {
        return completedMandatoryHours * hourlyWage;
    }

    @Override
    public int calculateOvertimePay() {
        return (int)Math.round(overtimeHours * hourlyWage * (1 + overtimeAllowance));
    }

    @Override
    public int calculateLoss() {
        return uncompletedMandatoryHours * hourlyWage;
    }
}
