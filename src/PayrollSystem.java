import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PayrollSystem {
    private List<Employee> employees = new ArrayList<>();
    private final String filename = "employees.txt";

    public boolean addEmployee(Employee employee) {
        for (Employee e : employees) {
            if (e.getId() == employee.getId()) {
                return false;
            }
        }
        employees.add(employee);
        return true;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public Employee findEmployee(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public List<Employee> findEmployeesByName(String name) {
        List<Employee> found = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getName().equalsIgnoreCase(name)) {
                found.add(e);
            }
        }
        return found;
    }

    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Employee e : employees) {
                if (e instanceof Manager) {
                    Manager m = (Manager) e;
                    writer.write("MANAGER," + m.getId() + "," + m.getName() + "," + m.getMonthlySalary() + "," + m.getBonus());
                } else if (e instanceof HourlyEmployee) {
                    HourlyEmployee h = (HourlyEmployee) e;
                    writer.write("HOURLY," + h.getId() + "," + h.getName() + "," + h.getHourlyRate() + "," + h.getHoursWorked());
                } else if (e instanceof SalariedEmployee) {
                    SalariedEmployee s = (SalariedEmployee) e;
                    writer.write("SALARIED," + s.getId() + "," + s.getName() + "," + s.getMonthlySalary());
                }
                writer.newLine();
            }
            System.out.println("Data successfully saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(filename);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String type = parts[0];
                int id = Integer.parseInt(parts[1]);
                String name = parts[2];

                if (type.equals("MANAGER")) {
                    double salary = Double.parseDouble(parts[3]);
                    double bonus = Double.parseDouble(parts[4]);
                    employees.add(new Manager(id, name, salary, bonus));
                } else if (type.equals("HOURLY")) {
                    double rate = Double.parseDouble(parts[3]);
                    int hours = Integer.parseInt(parts[4]);
                    employees.add(new HourlyEmployee(id, name, rate, hours));
                } else if (type.equals("SALARIED")) {
                    double salary = Double.parseDouble(parts[3]);
                    employees.add(new SalariedEmployee(id, name, salary));
                }
            }
            System.out.println("Data loaded from " + filename);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}