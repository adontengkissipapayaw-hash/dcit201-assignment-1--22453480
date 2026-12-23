// Name: Papa Yaw Adonteng-Kissi | Student ID: 22453480 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Mensah", "ST001", 5000),
            new HourlyEmployee("Yaw Asare", "ST002", 25, 175),
            new CommissionEmployee("Esi Owusu", "ST003", 2500, 10000, 0.05),
            new Intern("Kofi Appiah", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2], 15));
    }
}
