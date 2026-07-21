import java.util.ArrayList;

class Student {
    int rollNo;
    String name;
    int mark;
    
    public Student(int rollNo, String name, int mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }
}

public class StudentCount {
    public static void main(String[] args) {
        ArrayList<Student> al = new ArrayList<>();
        al.add(new Student(1, "Amit", 75));
        al.add(new Student(2, "Priya", 45));
        al.add(new Student(3, "Rahul", 60));
        al.add(new Student(4, "Neha", 30));
        al.add(new Student(5, "Kiran", 55));
        
        long count = al.stream()
            .filter(s -> s.mark >= 50)
            .count();
            
        System.out.println("Count of students who cleared: " + count);
    }
}