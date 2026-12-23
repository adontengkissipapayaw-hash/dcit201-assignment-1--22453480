// Name: Papa Yaw Adonteng-Kissi | Student ID: 22453480 | Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) total += employee.calculatePay();
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        } else if (employee instanceof CommissionEmployee commission) {
            return employee.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";
        } else if (employee instanceof Intern) {
            return employee.getName() + " receives a fixed amount.";
        } else {
            return employee.getName() + " receives a monthly salary.";
        }
    }
}
