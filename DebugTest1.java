import java.util.ArrayList;
import java.util.List;

public class DebugTest1 {
    public static void main(String[] args) {
        System.out.println("=== DETAILED TEST CASE 1 ===\n");
        
        List<Process> processes = new ArrayList<>();
        processes.add(new Process("P1", 0, 8, 3, 0));
        processes.add(new Process("P2", 1, 4, 1, 0));
        processes.add(new Process("P3", 2, 2, 4, 0));
        processes.add(new Process("P4", 3, 1, 2, 0));
        processes.add(new Process("P5", 4, 3, 5, 0));
        
        PriorityScheduler scheduler = new PriorityScheduler();
        scheduler.schedule(processes, 1, 5);
        
        System.out.println("\n--- EXPECTED vs ACTUAL ---");
        System.out.println("Process | Expected WT | Actual WT | Expected TAT | Actual TAT");
        System.out.println("--------|-------------|-----------|--------------|------------");
        int[] expectedWT = {9, 1, 16, 6, 17};
        int[] expectedTAT = {17, 5, 18, 7, 20};
        
        for (int i = 0; i < processes.size(); i++) {
            Process p = processes.get(i);
            System.out.printf("%-7s | %11d | %9d | %12d | %10d%s\n",
                p.getName(),
                expectedWT[i], p.getWaitingTime(),
                expectedTAT[i], p.getTurnaroundTime(),
                (expectedWT[i] == p.getWaitingTime() ? " ✓" : " ✗"));
        }
        
        double totalWT = 0, totalTAT = 0;
        for (Process p : processes) {
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }
        System.out.printf("\nExpected Avg: WT=9.8, TAT=13.4\n");
        System.out.printf("Actual Avg:   WT=%.1f, TAT=%.1f\n", 
            totalWT / processes.size(), totalTAT / processes.size());
    }
}
