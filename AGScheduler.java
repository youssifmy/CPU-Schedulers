import java.util.*;

public class AGScheduler implements Scheduler {

    @Override
    public void schedule(List<Process> processes, int contextSwitchTime) {

        Queue<Process> readyQueue = new LinkedList<>();
        int time = 0;
        int finished = 0;

        // reset
        for (Process p : processes) {
            p.reset();
        }

        System.out.println("\n--- AG Scheduling Execution Trace ---");

        while (finished < processes.size()) {

            // add arrivals
            for (Process p : processes) {
                if (p.getArrivalTime() <= time &&
                    p.getRemainingTime() > 0 &&
                    !readyQueue.contains(p)) {
                    readyQueue.add(p);
                }
            }

            if (readyQueue.isEmpty()) {
                time++;
                continue;
            }

            Process cur = readyQueue.poll();
            System.out.println("Time " + time + ": " + cur.getName() + " starts executing.");

            int quantum = cur.getQuantum();
            int used = 0;

            int q25 = (int) Math.ceil(quantum * 0.25);
            int q50 = (int) Math.ceil(quantum * 0.50);

            /* ================= Phase 1 : FCFS ================= */
            while (used < q25 && cur.getRemainingTime() > 0) {
                cur.setRemainingTime(cur.getRemainingTime() - 1);
                time++;
                used++;
                addArrivals(processes, readyQueue, time);
            }

            /* ========== Phase 2 : Non-Preemptive Priority ====== */
            while (used < q50 && cur.getRemainingTime() > 0) {
                cur.setRemainingTime(cur.getRemainingTime() - 1);
                time++;
                used++;
                addArrivals(processes, readyQueue, time);
            }

            /* ================= Phase 3 : Preemptive SJF ======== */
            boolean preempted = false;

            while (used < quantum && cur.getRemainingTime() > 0) {

                Process shortest = getShortest(readyQueue);

                if (shortest != null &&
                    shortest.getRemainingTime() < cur.getRemainingTime()) {
                    preempted = true;
                    break;
                }

                cur.setRemainingTime(cur.getRemainingTime() - 1);
                time++;
                used++;
                addArrivals(processes, readyQueue, time);
            }

            int remainingQuantum = quantum - used;

            /* ================= Result ================= */

            if (cur.getRemainingTime() == 0) {
                finished++;
                cur.setCompletionTime(time);
                cur.setTurnaroundTime(time - cur.getArrivalTime());
                cur.setWaitingTime(cur.getTurnaroundTime() - cur.getBurstTime());
                cur.setQuantum(0);
                System.out.println("Time " + time + ": " + cur.getName() + " finished.");
            }
            else if (used == quantum) {
                cur.setQuantum(quantum + 2);
                readyQueue.add(cur);
            }
            else if (!preempted || used <= q50) {
                cur.setQuantum(quantum + (int) Math.ceil(remainingQuantum / 2.0));
                readyQueue.add(cur);
            }
            else {
                cur.setQuantum(quantum + remainingQuantum);
                readyQueue.add(cur);
            }

            time += contextSwitchTime;
        }

        System.out.println("\n--- Quantum History ---");
        for (Process p : processes) {
            System.out.println(p.getName() + " -> " + p.getQuantumHistory());
        }
    }

    private void addArrivals(List<Process> processes, Queue<Process> q, int time) {
        for (Process p : processes) {
            if (p.getArrivalTime() <= time &&
                p.getRemainingTime() > 0 &&
                !q.contains(p)) {
                q.add(p);
            }
        }
    }

    private Process getShortest(Queue<Process> q) {
        Process min = null;
        for (Process p : q) {
            if (min == null || p.getRemainingTime() < min.getRemainingTime()) {
                min = p;
            }
        }
        return min;
    }
}
