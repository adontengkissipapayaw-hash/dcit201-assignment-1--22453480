// Name: Papa Yaw Adonteng-Kissi | Student ID: 22453480 | Question 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(hoursWorked, 160);
        double overtimeHours = Math.max(hoursWorked - 160, 0);
        return regularHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() { return "Hourly"; }
}
