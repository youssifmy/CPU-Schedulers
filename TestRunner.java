import java.util.ArrayList;
import java.util.List;

public class TestRunner {
    public static void main(String[] args) {
        // Test Case 1
        System.out.println("=== Testing Test Case 1 ===\n");
        List<Process> processes1 = new ArrayList<>();
        processes1.add(new Process("P1", 0, 8, 3, 0));
        processes1.add(new Process("P2", 1, 4, 1, 0));
        processes1.add(new Process("P3", 2, 2, 4, 0));
        processes1.add(new Process("P4", 3, 1, 2, 0));
        processes1.add(new Process("P5", 4, 3, 5, 0));
        
        PriorityScheduler scheduler = new PriorityScheduler();
        scheduler.schedule(processes1, 1, 5);  // agingInterval=5
        
        System.out.println("\n--- EXPECTED Test 1 ---");
        System.out.println("Execution Order: [P1, P2, P1, P4, P1, P3, P5]");
        System.out.println("Avg WT: 9.8, Avg TAT: 13.4");
        
        System.out.println("--- ACTUAL Test 1 ---");
        double totalWT = 0, totalTAT = 0;
        for (Process p : processes1) {
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }
        System.out.printf("Avg WT: %.1f, Avg TAT: %.1f\n", totalWT / processes1.size(), totalTAT / processes1.size());
        
        // Test Case 2
        System.out.println("\n\n=== Testing Test Case 2 ===\n");
        List<Process> processes2 = new ArrayList<>();
        processes2.add(new Process("P1", 0, 6, 3, 0));
        processes2.add(new Process("P2", 0, 3, 1, 0));
        processes2.add(new Process("P3", 0, 8, 2, 0));
        processes2.add(new Process("P4", 0, 4, 4, 0));
        processes2.add(new Process("P5", 0, 2, 5, 0));
        
        scheduler.schedule(processes2, 1, 5);  // agingInterval=5
        
        System.out.println("\n--- EXPECTED Test 2 ---");
        System.out.println("Execution Order: [P2, P3, P1, P3, P1, P3, P4, P5]");
        System.out.println("Avg WT: 15.4, Avg TAT: 20.0");
        
        System.out.println("--- ACTUAL Test 2 ---");
        totalWT = 0; totalTAT = 0;
        for (Process p : processes2) {
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }
        System.out.printf("Avg WT: %.1f, Avg TAT: %.1f\n", totalWT / processes2.size(), totalTAT / processes2.size());
        
        // Test Case 3
        System.out.println("\n\n=== Testing Test Case 3 ===\n");
        List<Process> processes3 = new ArrayList<>();
        processes3.add(new Process("P1", 0, 10, 5, 0));
        processes3.add(new Process("P2", 2, 5, 1, 0));
        processes3.add(new Process("P3", 5, 3, 2, 0));
        processes3.add(new Process("P4", 8, 7, 1, 0));
        processes3.add(new Process("P5", 10, 2, 3, 0));
        
        scheduler.schedule(processes3, 1, 4);  // agingInterval=4
        
        System.out.println("\n--- EXPECTED Test 3 ---");
        System.out.println("Execution Order: [P1, P2, P4, P3, P4, P1, P4, P5]");
        System.out.println("Avg WT: 12.2, Avg TAT: 17.6");
        
        System.out.println("--- ACTUAL Test 3 ---");
        totalWT = 0; totalTAT = 0;
        for (Process p : processes3) {
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }
        System.out.printf("Avg WT: %.1f, Avg TAT: %.1f\n", totalWT / processes3.size(), totalTAT / processes3.size());
    }
}
