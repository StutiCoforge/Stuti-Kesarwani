package com.Coforge.Day6prj;

import java.util.HashSet;
import java.util.Scanner;

public class Main {
    static HashSet<Employee> empSet = new HashSet<>();

    static {
        empSet.add(Employee.builder().empId(123).empName("Stuti").salary(80000).build());
        empSet.add(Employee.builder().empId(124).empName("Swetha").salary(70000).build());
        empSet.add(Employee.builder().empId(125).empName("Srija").salary(60000).build());
        empSet.add(Employee.builder().empId(126).empName("Swathi").salary(50000).build());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while (run) {
            System.out.println();
            System.out.println("=== Employee CRUD Menu ===");
            System.out.println("1. List all employees");
            System.out.println("2. Add employee");
            System.out.println("3. Update employee");
            System.out.println("4. Delete employee");
            System.out.println("5. Find employee by ID");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> listEmployees();
                case "2" -> addEmployee(sc);
                case "3" -> updateEmployee(sc);
                case "4" -> deleteEmployee(sc);
                case "5" -> findEmployee(sc);
                case "6" -> run = false;
                default -> System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    static void listEmployees() {
        if (empSet.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        empSet.forEach(System.out::println);
    }

    static void addEmployee(Scanner sc) {
        long id = readLong(sc, "Enter empId: ");
        if (findById(id) != null) {
            System.out.println("Employee with this ID already exists.");
            return;
        }
        String name = readLine(sc, "Enter empName: ");
        double salary = readDouble(sc, "Enter salary: ");
        empSet.add(Employee.builder().empId(id).empName(name).salary(salary).build());
        System.out.println("Employee added.");
    }

    static void updateEmployee(Scanner sc) {
        long id = readLong(sc, "Enter empId to update: ");
        Employee existing = findById(id);
        if (existing == null) {
            System.out.println("Employee not found.");
            return;
        }
        String name = readLine(sc, "Enter new name (leave blank to keep '" + existing.getEmpName() + "'): ");
        String salaryStr = readLine(sc, "Enter new salary (leave blank to keep " + existing.getSalary() + "): ");

        if (!name.isBlank()) existing.setEmpName(name);
        if (!salaryStr.isBlank()) {
            try {
                existing.setSalary(Double.parseDouble(salaryStr.trim()));
            } catch (NumberFormatException ex) {
                System.out.println("Invalid salary. Keeping previous value.");
            }
        }
        System.out.println("Employee updated: " + existing);
    }

    static void deleteEmployee(Scanner sc) {
        long id = readLong(sc, "Enter empId to delete: ");
        Employee existing = findById(id);
        if (existing == null) {
            System.out.println("Employee not found.");
            return;
        }
        empSet.remove(existing);
        System.out.println("Employee deleted.");
    }

    static void findEmployee(Scanner sc) {
        long id = readLong(sc, "Enter empId to find: ");
        Employee e = findById(id);
        System.out.println(e == null ? "Employee not found." : e);
    }

    // --- helpers ---
    static Employee findById(long id) {
        for (Employee e : empSet) {
            if (e.getEmpId() == id) return e;
        }
        return null;
    }

    static long readLong(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Long.parseLong(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }

    static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }

    static String readLine(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
}