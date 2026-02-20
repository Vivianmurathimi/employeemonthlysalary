public class IntellectualEmployee extends Employee {
    public final int baseSalary;
    public final int overtimeAllowance;

    public IntellectualEmployee(String id, String name, int hours, int baseSalary, int overtimeAllowance) {
        super(id, name, "intellectual", hours);
        this.baseSalary = baseSalary;
        this.overtimeAllowance = overtimeAllowance;
    }

    @Override
    public int calculateSalary() {
        return baseSalary + (overtimeHours * overtimeAllowance);
    }

    @Override
    public int calculateBase() {
        return baseSalary;
    }

    @Override
    public int calculateOvertimePay() {
        return overtimeHours * overtimeAllowance;
    }

    @Override
    public int calculateLoss() {
        return uncompletedMandatoryHours * (baseSalary / 30);
    }
}
