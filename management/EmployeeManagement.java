package management;

import java.util.*;

public class EmployeeManagement {
    public static void main(String a[]) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Sai", "Computer Science", 80000));
        employees.add(new Employee(102, "Vamsi", "Computer Science", 100000));
        employees.add(new Employee(103, "Appa", "Automobile Science", 50000));
        employees.add(new Employee(104, "Akhil", "Electrical Science", 40000));

        Set<String> departements = new HashSet<>();
        for (Employee e : employees) {
            departements.add(e.getDepartment());
        }
        Queue<Employee> taskQueue = new LinkedList<>(employees);
        Map<Integer, String> employeeMap = new HashMap<>();
        for (Employee e : employees) {
            employeeMap.put(e.getId(), e.getName());
        }
        System.out.println("All Employees:");
        for (Employee e : employees) {
            System.out.println(e);
        }
        System.out.println("\nDepartments: " + departements);
        System.out.println("\nQueue Processing: ");
        while (!taskQueue.isEmpty()) {
            System.out.println("Processing: " + taskQueue.poll());
        }

        System.out.println("\nLookup Employee by ID (102): " + employeeMap.get(102));
    }

}
