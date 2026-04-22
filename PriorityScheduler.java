import java.util.*;

public class PriorityScheduler implements Scheduler {

    @Override
    public void schedule(List<Process> processes, int contextSwitchTime) {
        schedule(processes, contextSwitchTime, 5);
    }
    
    public void schedule(List<Process> processes, int contextSwitchTime, int agingInterval) {
        initializeProcesses(processes);
        
        Map<Process, Integer> priorityLevels = new HashMap<>();
        Map<Process, Integer> agingTimestamps = new HashMap<>();
        List<String> executionSequence = new ArrayList<>();
        String previouslyRan = null;
        int currentTime = 0;
        int finishedCount = 0;
        Process runningProcess = null;
        
        initializeMaps(processes, priorityLevels, agingTimestamps);
        System.out.println("\n--- Preemptive Priority Execution Trace ---");
        
        while (finishedCount < processes.size()) {
            applyAgingToWaitingProcesses(processes, currentTime, agingInterval, priorityLevels, agingTimestamps);
            
            List<Process> available = getReadyProcesses(processes, currentTime);
            if (available.isEmpty()) {
                currentTime++;
                continue;
            }
            
            Process nextProcess = selectHighestPriorityProcess(available, priorityLevels);
            
            boolean needsSwitch = runningProcess != null && !runningProcess.getName().equals(nextProcess.getName());
            if (needsSwitch) {
                trackExecutionChange(executionSequence, nextProcess, previouslyRan);
                previouslyRan = nextProcess.getName();
                
                System.out.println("Time " + currentTime + ": Context Switch (" + contextSwitchTime + " units)");
                currentTime = performContextSwitch(processes, currentTime, contextSwitchTime, agingInterval, 
                                                    priorityLevels, agingTimestamps, nextProcess.getName());
                
                available = getReadyProcesses(processes, currentTime);
                if (!available.isEmpty()) {
                    Process reselected = selectHighestPriorityProcess(available, priorityLevels);
                    if (!reselected.getName().equals(nextProcess.getName())) {
                        trackExecutionChange(executionSequence, reselected, previouslyRan);
                        previouslyRan = reselected.getName();
                        System.out.println("Time " + currentTime + ": Context Switch (" + contextSwitchTime + " units)");
                        currentTime = performContextSwitch(processes, currentTime, contextSwitchTime, agingInterval, 
                                                            priorityLevels, agingTimestamps, reselected.getName());
                    }
                    nextProcess = reselected;
                }
            } else {
                trackExecutionChange(executionSequence, nextProcess, previouslyRan);
                previouslyRan = nextProcess.getName();
            }
            
            boolean isNewProcess = runningProcess == null || !runningProcess.getName().equals(nextProcess.getName());
            if (isNewProcess) {
                System.out.println("Time " + currentTime + ": " + nextProcess.getName() + " starts executing.");
            }
            
            runningProcess = nextProcess;
            runningProcess.setRemainingTime(runningProcess.getRemainingTime() - 1);
            agingTimestamps.put(runningProcess, currentTime + 1);
            currentTime++;
            
            if (runningProcess.getRemainingTime() == 0) {
                finalizeProcess(runningProcess, currentTime);
                finishedCount++;
                previouslyRan = null;
            }
        }
        
        System.out.println("\nExecution Order: " + executionSequence);
    }
    
    private void initializeProcesses(List<Process> processes) {
        for (Process p : processes) {
            p.reset();
        }
    }
    
    private void initializeMaps(List<Process> processes, Map<Process, Integer> priorityLevels, 
                                Map<Process, Integer> agingTimestamps) {
        for (Process p : processes) {
            priorityLevels.put(p, p.getPriority());
            agingTimestamps.put(p, p.getArrivalTime());
        }
    }
    
    private void applyAgingToWaitingProcesses(List<Process> processes, int currentTime, int agingInterval,
                                               Map<Process, Integer> priorityLevels, Map<Process, Integer> agingTimestamps) {
        for (Process p : processes) {
            if (p.getRemainingTime() <= 0 || p.getArrivalTime() > currentTime) {
                continue;
            }
            
            int checkpoint = agingTimestamps.get(p);
            int timeDiff = currentTime - checkpoint;
            
            while (agingInterval > 0 && timeDiff >= agingInterval) {
                int currentPrio = priorityLevels.get(p);
                if (currentPrio > 1) {
                    priorityLevels.put(p, currentPrio - 1);
                }
                checkpoint += agingInterval;
                timeDiff = currentTime - checkpoint;
            }
            agingTimestamps.put(p, checkpoint);
        }
    }
    
    private List<Process> getReadyProcesses(List<Process> processes, int currentTime) {
        List<Process> ready = new ArrayList<>();
        for (Process p : processes) {
            if (p.getArrivalTime() <= currentTime && p.getRemainingTime() > 0) {
                ready.add(p);
            }
        }
        return ready;
    }
    
    private Process selectHighestPriorityProcess(List<Process> candidates, Map<Process, Integer> priorityLevels) {
        candidates.sort(Comparator.comparingInt((Process p) -> priorityLevels.get(p))
                                   .thenComparingInt(Process::getArrivalTime)
                                   .thenComparing(Process::getName));
        return candidates.get(0);
    }
    
    private void trackExecutionChange(List<String> executionSequence, Process process, String previouslyRan) {
        if (previouslyRan == null || !previouslyRan.equals(process.getName())) {
            executionSequence.add(process.getName());
        }
    }
    
    private int performContextSwitch(List<Process> processes, int startTime, int switchDuration, int agingInterval,
                                      Map<Process, Integer> priorityLevels, Map<Process, Integer> agingTimestamps, 
                                      String excludeProcess) {
        int time = startTime;
        int switchUnits = 0;
        while (switchUnits < switchDuration) {
            time++;
            switchUnits++;
            
            for (Process p : processes) {
                if (p.getRemainingTime() <= 0 || p.getArrivalTime() > time || p.getName().equals(excludeProcess)) {
                    continue;
                }
                
                int checkpoint = agingTimestamps.get(p);
                int elapsed = time - checkpoint;
                
                while (agingInterval > 0 && elapsed >= agingInterval) {
                    int prio = priorityLevels.get(p);
                    if (prio > 1) {
                        priorityLevels.put(p, prio - 1);
                    }
                    checkpoint += agingInterval;
                    elapsed = time - checkpoint;
                }
                agingTimestamps.put(p, checkpoint);
            }
        }
        return time;
    }
    
    private void finalizeProcess(Process process, int completionTime) {
        process.setCompletionTime(completionTime);
        int turnaround = completionTime - process.getArrivalTime();
        process.setTurnaroundTime(turnaround);
        process.setWaitingTime(turnaround - process.getBurstTime());
        System.out.println("Time " + completionTime + ": " + process.getName() + " finished.");
    }
}

// last editttttt
