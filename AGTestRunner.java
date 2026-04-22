import java.util.ArrayList;
import java.util.List;

public class AGTestRunner {

    public static void main(String[] args) {

        // ====== CHANGE INPUT HERE ======
        List<Process> processes = new ArrayList<>();

        processes.add(new Process("P1", 0, 10, 3, 4));
        processes.add(new Process("P2", 0, 8, 1, 5));
        processes.add(new Process("P3", 0, 12, 2, 6));
        processes.add(new Process("P4", 0, 6, 4, 3));
        processes.add(new Process("P5", 0, 9, 5, 4));

        int contextSwitch = 0; // examples usually assume 0

        // ====== RUN AG ======
        Scheduler ag = new AGScheduler();
        ag.schedule(processes, contextSwitch);

        // ====== PRINT FINAL RESULTS ======
        System.out.println("\n================ FINAL RESULTS ================");
        System.out.printf("%-5s %-10s %-15s %s%n",
                "P", "WT", "TAT", "QuantumHistory");
        System.out.println("------------------------------------------------");

        double totalWT = 0;
        double totalTAT = 0;

        for (Process p : processes) {
            System.out.printf("%-5s %-10d %-15d %s%n",
                    p.getName(),
                    p.getWaitingTime(),
                    p.getTurnaroundTime(),
                    p.getQuantumHistory());

            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }

        System.out.println("------------------------------------------------");
        System.out.printf("Average WT: %.2f%n", totalWT / processes.size());
        System.out.printf("Average TAT: %.2f%n", totalTAT / processes.size());
    }
}