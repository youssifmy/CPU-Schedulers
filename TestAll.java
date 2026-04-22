import java.util.ArrayList;
import java.util.List;

public class TestAll {
    public static void main(String[] args) {
        PriorityScheduler scheduler = new PriorityScheduler();
        
        // Test Case 4
        System.out.println("=== TEST CASE 4 ===");
        List<Process> test4 = new ArrayList<>();
        test4.add(new Process("P1", 0, 12, 2, 0));
        test4.add(new Process("P2", 4, 9, 3, 0));
        test4.add(new Process("P3", 8, 15, 1, 0));
        test4.add(new Process("P4", 12, 6, 4, 0));
        test4.add(new Process("P5", 16, 11, 2, 0));
        test4.add(new Process("P6", 20, 5, 5, 0));
        
        scheduler.schedule(test4, 2, 6);  // CS=2, agingInterval=6
        
        System.out.println("\nEXPECTED: [P1, P3, P1, P2, P3, P4, P5, P6]");
        
        // Test Case 5
        System.out.println("\n\n=== TEST CASE 5 ===");
        List<Process> test5 = new ArrayList<>();
        test5.add(new Process("P1", 0, 3, 3, 0));
        test5.add(new Process("P2", 1, 2, 1, 0));
        test5.add(new Process("P3", 2, 4, 2, 0));
        test5.add(new Process("P4", 3, 1, 4, 0));
        test5.add(new Process("P5", 4, 3, 5, 0));
        
        scheduler.schedule(test5, 1, 3);  // CS=1, agingInterval=3
        
        System.out.println("\nEXPECTED: [P1, P2, P1, P3, P1, P3, P4, P5]");
        
        // Test Case 6
        System.out.println("\n\n=== TEST CASE 6 ===");
        List<Process> test6 = new ArrayList<>();
        test6.add(new Process("P1", 0, 14, 4, 0));
        test6.add(new Process("P2", 3, 7, 2, 0));
        test6.add(new Process("P3", 6, 10, 5, 0));
        test6.add(new Process("P4", 9, 5, 1, 0));
        test6.add(new Process("P5", 12, 8, 3, 0));
        test6.add(new Process("P6", 15, 4, 6, 0));
        
        scheduler.schedule(test6, 1, 5);  // CS=1, agingInterval=5
        
        System.out.println("\nEXPECTED: [P1, P2, P4, P2, P4, P1, P3, P4, P5, P6]");
    }
}
