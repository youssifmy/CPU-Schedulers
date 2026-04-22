
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class SJFScheduler implements Scheduler {

    @Override
    public void schedule(List<Process> processes, int contextSwitchTime) {
        // 1. Reset processes to ensure clean state
        for (Process p : processes) {
            p.setRemainingTime(p.getBurstTime()); // Reset remaining time
            // We do NOT reset quantum here as SJF doesn't use it
        }

        int currentTime = 0;
        int completed = 0;
        int n = processes.size();
        Process lastProcess = null;
        
        // Priority Queue: Orders by Remaining Time (Ascending), then Arrival Time
        PriorityQueue<Process> readyQueue = new PriorityQueue<>(
            Comparator.comparingInt(Process::getRemainingTime)
                      .thenComparingInt(Process::getArrivalTime)
        );

        System.out.println("\n--- Preemptive SJF Execution Trace ---");

        while (completed != n) {
            // Check for new arrivals at 'currentTime'
            for (Process p : processes) {
                if (p.getArrivalTime() <= currentTime && 
                    p.getRemainingTime() > 0 && 
                    !readyQueue.contains(p) && 
                    p != lastProcess) { // Don't re-add if it's the one currently running logic 
                    readyQueue.add(p);
                }
            }

            // If we have a running process (lastProcess) that isn't finished, 
            // we must compare it against the queue to see if it's still the shortest.
            if (lastProcess != null && lastProcess.getRemainingTime() > 0) {
                readyQueue.add(lastProcess); 
            }

            if (!readyQueue.isEmpty()) {
                Process currentProcess = readyQueue.poll();

                // Context Switch Handling 
                // Occurs if the CPU switches processes (and it's not the first process starting)
                if (lastProcess != null && currentProcess != lastProcess) {
                    System.out.println("Time " + currentTime + ": Context Switch (" + contextSwitchTime + " units)");
                    currentTime += contextSwitchTime;
                }

                // Log execution start for visualization
                if (currentProcess != lastProcess) {
                    System.out.println("Time " + currentTime + ": " + currentProcess.getName() + " starts executing.");
                }

                // Execute for 1 unit of time (Preemptive granularity)
                currentProcess.setRemainingTime(currentProcess.getRemainingTime() - 1);
                currentTime++;
                
                // Update tracker
                lastProcess = currentProcess;

                // Check Completion
                if (currentProcess.getRemainingTime() == 0) {
                    completed++;
                    currentProcess.setCompletionTime(currentTime);
                    currentProcess.setTurnaroundTime(currentProcess.getCompletionTime() - currentProcess.getArrivalTime());
                    currentProcess.setWaitingTime(currentProcess.getTurnaroundTime() - currentProcess.getBurstTime());
                    
                    System.out.println("Time " + currentTime + ": " + currentProcess.getName() + " finished.");
                    lastProcess = null; // CPU is free next cycle unless picked up
                }
            } else {
                // CPU is idle
                System.out.println("Time " + currentTime + ": Idle");
                currentTime++;
            }
        }
    }
}