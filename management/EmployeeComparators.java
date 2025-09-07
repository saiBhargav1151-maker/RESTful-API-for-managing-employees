package management;

import java.util.Comparator;

public class EmployeeComparators {
    public static Comparator<Employee> bySalDesc = (i, j) -> Double.compare(i.getSalary(), j.getSalary());
    public static Comparator<Employee> byNameAsc = (i, j) -> i.getName().compareTo(j.getName());
}
