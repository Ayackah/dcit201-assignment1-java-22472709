// Name: Ackah Anthony Yamekeh
// Student ID: 22472709
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];

        staff[0] = new Employee("Ama Mensah", "E001", 3000);
        staff[1] = new HourlyEmployee("Kojo Asare", "E002", 20, 180);
        staff[2] = new CommissionEmployee("Efua Boateng", "E003", 2000, 10000, 0.05);
        staff[3] = new Intern("Kofi Owusu", "E004");

        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.printf("Bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}
