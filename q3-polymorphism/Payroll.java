// Henry Ofosuhene 22490019 q3-polymorphism
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            if (employee != null) {
                total += employee.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    // Supply percentage as 10 for 10%, 15 for 15%, etc.
    public static double calculateBonus(Employee e, double percent) {
        if (e == null || percent < 0) {
            return 0.0;
        }
        return e.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS "
                    + String.format(java.util.Locale.US, "%.2f",
                                    commission.getSalesTotal()) + ".";
        } else if (e instanceof Intern) {
            return e.getName() + " is on a fixed stipend of GHS 1200.00.";
        } else {
            return e.getName() + " is on a fixed monthly salary.";
        }
    }
}
