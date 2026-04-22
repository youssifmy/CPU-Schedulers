import java.util.ArrayList;
import java.util.List;

public class SimplePriorityTest {
    public static void main(String[] args) {
        PriorityScheduler scheduler = new PriorityScheduler();
        
        // Test Case 1: Basic mixed arrivals
        System.out.println("=== TEST CASE 1 ===");
        List<Process> processes = new ArrayList<>();
        processes.add(new Process("P1", 0, 8, 3, 0));
        processes.add(new Process("P2", 1, 4, 1, 0));
        processes.add(new Process("P3", 2, 2, 4, 0));
        processes.add(new Process("P4", 3, 1, 2, 0));
        processes.add(new Process("P5", 4, 3, 5, 0));
        
        scheduler.schedule(processes, 1);
        printResults(processes);
        
        // Test Case 2: All arrive at time 0
        System.out.println("\n=== TEST CASE 2 ===");
        processes = new ArrayList<>();
        processes.add(new Process("P1", 0, 6, 3, 0));
        processes.add(new Process("P2", 0, 3, 1, 0));
        processes.add(new Process("P3", 0, 8, 2, 0));
        processes.add(new Process("P4", 0, 4, 4, 0));
        processes.add(new Process("P5", 0, 2, 5, 0));
        
        scheduler.schedule(processes, 1);
        printResults(processes);
    }
    
    private static void printResults(List<Process> processes) {
        System.out.println("\n=== RESULTS ===");
        System.out.println("Process\tWT\tTAT\tCompletion");
        System.out.println("----------------------------------------");
        
        double totalWT = 0, totalTAT = 0;
        
        for (Process p : processes) {
            System.out.printf("%s\t%d\t%d\t%d\n", 
                p.getName(), 
                p.getWaitingTime(), 
                p.getTurnaroundTime(),
                p.getCompletionTime());
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }
        
        System.out.println("----------------------------------------");
        System.out.printf("Avg WT:  %.2f\n", totalWT / processes.size());
        System.out.printf("Avg TAT: %.2f\n", totalTAT / processes.size());
    }
}
