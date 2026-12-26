// Henry Ofosuhene 22490019 q3-polymorphism
public class Main {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000.00),
            new HourlyEmployee("Kojo Asare", "ST002", 25.00, 170),
            new CommissionEmployee("Abena Owusu", "ST003",
                    2500.00, 10000.00, 0.05),
            new Intern("Yaw Boateng", "ST004")
        };

        System.out.println("STAFF PAYROLL");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println();
        System.out.printf("Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.println();
        System.out.println("BONUS CALCULATIONS");
        System.out.printf("Ama's default bonus (10%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf("Kojo's bonus (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[1], 15.0));

        System.out.println();
        System.out.println("STAFF DESCRIPTIONS");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
