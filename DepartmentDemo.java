import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class DepartmentDemo {

    public static void main(String[] args) {
        
        // ArrayList to store department names
        ArrayList<String> departments = new ArrayList<>();

        // Add department names to the ArrayList
        departments.add("CSE");
        departments.add("IT");
        departments.add("MECH");
        departments.add("CIVIL");
        departments.add("ENV");
        departments.add("PROD");
        departments.add("BIO");
        departments.add("ENTC");

        // Display size of ArrayList
        System.out.println("Size of ArrayList: " + departments.size());

        // Remove a department (PROD)
        departments.remove("PROD");
        System.out.println("Department 'PROD' removed.");

        // Display departments using Iterator
        Iterator<String> iterator = departments.iterator();
        System.out.println("\nDepartments in ArrayList:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Queue using LinkedList to store department names
        Queue<String> departmentQueue = new LinkedList<>();

        // Add department names to the Queue
        departmentQueue.offer("CSE");
        departmentQueue.offer("IT");
        departmentQueue.offer("MECH");
        departmentQueue.offer("CIVIL");
        departmentQueue.offer("ENV");
        departmentQueue.offer("PROD");
        departmentQueue.offer("BIO");
        departmentQueue.offer("ENTC");

        // Poll departments from the Queue (remove and return)
        System.out.println("\nPolling from Queue:");
        System.out.println("Polled: " + departmentQueue.poll());
        System.out.println("Polled: " + departmentQueue.poll());
        System.out.println("Polled: " + departmentQueue.poll());

        // Display remaining departments in the Queue
        System.out.println("\nRemaining departments in Queue:");
        while (!departmentQueue.isEmpty()) {
            System.out.println(departmentQueue.poll());
        }
    }
}
