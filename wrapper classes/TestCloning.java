class Employee implements Cloneable {
    int id;
    String name;
    double salary;
    
    Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    public void display(){
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class TestCloning {
    public static void main(String[] args) {
        try {
            Employee emp1 = new Employee(101, "Ravi", 50000.0);
            System.out.println("Original Object:");
            emp1.display();
            
            Employee emp2 = (Employee) emp1.clone();
            System.out.println("\nCloned Object:");
            emp2.display();
            
            emp1.name = "Suresh";
            emp1.salary = 60000.0;
            
            System.out.println("\nAfter changing original object:");
            System.out.println("Original Object:");
            emp1.display();
            
            System.out.println("Cloned Object:");
            emp2.display();
            
        } catch(CloneNotSupportedException e){
            System.out.println(e);
        }
    }
}