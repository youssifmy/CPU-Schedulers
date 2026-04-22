import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class RoundRobinScheduler implements Scheduler {

    private int timeQuantum;

    public RoundRobinScheduler(int timeQuantum) {
        this.timeQuantum = timeQuantum;
    }

    @Override
    public void schedule(List<Process> processes, int contextSwitchTime) {

        // Reset processes
        for (Process p : processes) {
            p.setRemainingTime(p.getBurstTime());
        }

        Queue<Process> readyQueue = new LinkedList<>();
        int currentTime = 0;
        int completed = 0;
        int n = processes.size();

        System.out.println("\n--- Round Robin Execution Trace ---");

        while (completed < n) {

            // Add arrived processes
            for (Process p : processes) {
                if (p.getArrivalTime() <= currentTime &&
                    p.getRemainingTime() > 0 &&
                    !readyQueue.contains(p)) {
                    readyQueue.add(p);
                }
            }

            if (readyQueue.isEmpty()) {
                System.out.println("Time " + currentTime + ": Idle");
                currentTime++;
                continue;
            }

            Process currentProcess = readyQueue.poll();
            System.out.println("Time " + currentTime + ": " + currentProcess.getName() + " starts executing.");

            int execTime = Math.min(timeQuantum, currentProcess.getRemainingTime());
            currentProcess.setRemainingTime(currentProcess.getRemainingTime() - execTime);
            currentTime += execTime;

            // Add newly arrived processes during execution
            for (Process p : processes) {
                if (p.getArrivalTime() <= currentTime &&
                    p.getRemainingTime() > 0 &&
                    !readyQueue.contains(p) &&
                    p != currentProcess) {
                    readyQueue.add(p);
                }
            }

            if (currentProcess.getRemainingTime() > 0) {
                readyQueue.add(currentProcess);
            } else {
                completed++;
                currentProcess.setCompletionTime(currentTime);
                currentProcess.setTurnaroundTime(
                        currentProcess.getCompletionTime() - currentProcess.getArrivalTime());
                currentProcess.setWaitingTime(
                        currentProcess.getTurnaroundTime() - currentProcess.getBurstTime());

                System.out.println("Time " + currentTime + ": " + currentProcess.getName() + " finished.");
            }

            // Context switch if CPU will run another process
            if (!readyQueue.isEmpty()) {
                System.out.println("Time " + currentTime + ": Context Switch (" + contextSwitchTime + " units)");
                currentTime += contextSwitchTime;
            }
        }
    }
}
