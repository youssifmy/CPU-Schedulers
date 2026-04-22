import java.util.ArrayList;
import java.util.List;

public class Process {
    private String name;
    private int arrivalTime;
    private int burstTime;
    private int priority;
    private int quantum; 
    
    // Execution variables
    private int remainingTime;
    private int waitingTime;
    private int turnaroundTime;
    private int completionTime;
    
    // Specific for AG Scheduling 
    private List<Integer> quantumHistory; 

    public Process(String name, int arrivalTime, int burstTime, int priority, int quantum) {
        this.name = name;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        this.quantum = quantum;
        this.remainingTime = burstTime;
        this.quantumHistory = new ArrayList<>();
        this.quantumHistory.add(quantum); // Record initial quantum
    }

    // Reset method for running multiple schedulers
    public void reset() {
        this.remainingTime = this.burstTime;
        this.waitingTime = 0;
        this.turnaroundTime = 0;
        this.completionTime = 0;
        // Note: We generally don't reset quantum history as it's specific to AG, 
        // but if AG runs multiple times, you might need to clear it.
        this.quantumHistory.clear(); 
        this.quantumHistory.add(this.quantum);
    }

    //Getters and Setters 
    public String getName() { return name; }
    public int getArrivalTime() { return arrivalTime; }
    public int getBurstTime() { return burstTime; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    
    public int getQuantum() { return quantum; }
    public void setQuantum(int quantum) { 
        this.quantum = quantum;
        this.quantumHistory.add(quantum); // Auto-log history whenever set
    }
    public List<Integer> getQuantumHistory() { return quantumHistory; }

    public int getRemainingTime() { return remainingTime; }
    public void setRemainingTime(int remainingTime) { this.remainingTime = remainingTime; }

    public int getWaitingTime() { return waitingTime; }
    public void setWaitingTime(int waitingTime) { this.waitingTime = waitingTime; }

    public int getTurnaroundTime() { return turnaroundTime; }
    public void setTurnaroundTime(int turnaroundTime) { this.turnaroundTime = turnaroundTime; }

    public int getCompletionTime() { return completionTime; }
    public void setCompletionTime(int completionTime) { this.completionTime = completionTime; }
}
