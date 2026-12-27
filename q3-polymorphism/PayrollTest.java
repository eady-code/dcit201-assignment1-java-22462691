// Name: Elim Abeiku Aduayaw
// Student ID: 22462691
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Darko", "S001", 4500),
            new HourlyEmployee("Kwame Asante", "S002", 20, 170),
            new CommissionEmployee("Efua Quaye", "S003", 2000, 15000, 0.05),
            new Intern("Yaw Owusu", "S004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus at 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("\n--- Hourly worker with no extra hours ---");
        System.out.println(new HourlyEmployee("Abena Osei", "S005", 20, 160));
    }
}
