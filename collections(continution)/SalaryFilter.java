import java.util.*;
import java.util.function.Predicate;

class Worker {
    private int workerId; private String workerName; private double workerSalary;
    Worker(int workerId, String workerName, double workerSalary) {
        this.workerId = workerId; this.workerName = workerName; this.workerSalary = workerSalary;
    }
    public String getWorkerName() { return workerName; }
    public double getWorkerSalary() { return workerSalary; }
}

public class SalaryFilter {
    public static void main(String[] args) {
        ArrayList<Worker> workers = new ArrayList<>();
        workers.add(new Worker(101, "Meena", 8500));
        workers.add(new Worker(102, "Rohit", 12000));
        workers.add(new Worker(103, "Sneha", 9500));
        workers.add(new Worker(104, "Vikram", 18000));
        
        Predicate<Worker> checkSalary = w -> w.getWorkerSalary() < 10000;
        for(Worker w : workers) {
            if(checkSalary.test(w)) System.out.println(w.getWorkerName());
        }
    }
}