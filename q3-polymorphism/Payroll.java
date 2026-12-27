// Name: Elim Abeiku Aduayaw
// Student ID: 22462691
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // percent is a whole percentage, so 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        }
        if (e instanceof CommissionEmployee c) {
            return String.format("%s sold goods worth GHS %.2f", c.getName(), c.getSalesTotal());
        }
        return String.format("%s is on a fixed amount of GHS %.2f", e.getName(), e.calculatePay());
    }
}
