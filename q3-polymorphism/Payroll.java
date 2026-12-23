// Name: Ackah Anthony Yamekeh
// Student ID: 22472709
// Question 3: Polymorphism

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee sales) {
            return sales.getName() + " sold GHS " + sales.getSalesTotal() + ".";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}

