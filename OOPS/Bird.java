public class Bird extends Animal {  // Inheritance
    
    // Override parent methods
    @Override
    public void eat(){
        System.out.println("Bird is pecking food");
    }
    
    @Override
    public void sleep(){
        System.out.println("Bird is sleeping in nest");
    }
    
    // New method
    public void fly(){
        System.out.println("Bird is flying");
    }
    
    public static void main(String[] args) {
        // 1. Animal object
        System.out.println("Animal Object:");
        Animal a = new Animal();
        a.eat();
        a.sleep();
        
        // 2. Bird object
        System.out.println("\nBird Object:");
        Bird b = new Bird();
        b.eat();    // overridden
        b.sleep();  // overridden
        b.fly();    // new method
    }
}