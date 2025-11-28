public class Manager extends SalariedEmployee {
    private double bonus;

    public Manager(int id, String name, double monthlySalary, double bonus) {
        super(id, name, monthlySalary);
        if (bonus < 0) {
            throw new IllegalArgumentException("Bonus cannot be negative");
        }
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary + bonus;
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " | Name: " + getName() + " | Type: Manager | Salary (w/ Bonus): " + calculateSalary();
    }
}