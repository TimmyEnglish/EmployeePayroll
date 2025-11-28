import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        PayrollSystem payroll = new PayrollSystem();

        payroll.loadFromFile();

        boolean running = true;
        System.out.println("Welcome to Employee Payroll System");

        while (running) {
            printMenu();
            int choice = readInt("Your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addHourlyEmployee(payroll);
                        break;
                    case 2:
                        addSalariedEmployee(payroll);
                        break;
                    case 3:
                        addManager(payroll);
                        break;
                    case 4:
                        printAllEmployees(payroll);
                        break;
                    case 5:
                        searchById(payroll);
                        break;
                    case 6:
                        searchByName(payroll);
                        break;
                    case 0:
                        payroll.saveToFile();
                        running = false;
                        System.out.println("Exiting system. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Data Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error occurred.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Hourly Employee");
        System.out.println("2. Add Salaried Employee");
        System.out.println("3. Add Manager");
        System.out.println("4. Show All Employees");
        System.out.println("5. Find Employee by ID");
        System.out.println("6. Find Employee by Name");
        System.out.println("0. Save & Exit");
    }

    private static void addHourlyEmployee(PayrollSystem payroll) {
        int id = readInt("Enter ID: ");
        String name = readString("Enter Name: ");
        double rate = readDouble("Enter Hourly Rate: ");
        int hours = readInt("Enter Hours Worked: ");

        boolean added = payroll.addEmployee(new HourlyEmployee(id, name, rate, hours));
        printResult(added);
    }

    private static void addSalariedEmployee(PayrollSystem payroll) {
        int id = readInt("Enter ID: ");
        String name = readString("Enter Name: ");
        double salary = readDouble("Enter Monthly Salary: ");

        boolean added = payroll.addEmployee(new SalariedEmployee(id, name, salary));
        printResult(added);
    }

    private static void addManager(PayrollSystem payroll) {
        int id = readInt("Enter ID: ");
        String name = readString("Enter Name: ");
        double salary = readDouble("Enter Monthly Salary: ");
        double bonus = readDouble("Enter Bonus: ");

        boolean added = payroll.addEmployee(new Manager(id, name, salary, bonus));
        printResult(added);
    }

    private static void printResult(boolean success) {
        if (success) {
            System.out.println("Success: Employee added.");
        } else {
            System.out.println("Error: Employee with this ID already exists.");
        }
    }

    private static void printAllEmployees(PayrollSystem payroll) {
        List<Employee> list = payroll.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("List is empty.");
        } else {
            System.out.println("\n--- EMPLOYEE LIST ---");
            for (Employee e : list) {
                System.out.println(e);
            }
        }
    }

    private static void searchById(PayrollSystem payroll) {
        int id = readInt("Enter ID to search: ");
        Employee e = payroll.findEmployee(id);
        if (e != null) {
            System.out.println("Found: " + e);
        } else {
            System.out.println("Employee not found.");
        }
    }

    private static void searchByName(PayrollSystem payroll) {
        String name = readString("Enter Name to search: ");
        List<Employee> found = payroll.findEmployeesByName(name);
        
        if (found.isEmpty()) {
            System.out.println("Employee not found.");
        } else {
            System.out.println("Found " + found.size() + " employee(s):");
            for (Employee e : found) {
                System.out.println(e);
            }
        }
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            System.out.print(prompt);
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input! Please enter a number (use comma or dot).");
            System.out.print(prompt);
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}