import java.util.Random;

// Abstract class
abstract class Compartment {
    public abstract String notice();
}

// Subclasses
class FirstClass extends Compartment {
    public String notice() {
        return "This is First Class Compartment. Reserved for VIP passengers.";
    }
}

class Ladies extends Compartment {
    public String notice() {
        return "This is Ladies Compartment. Only for women passengers.";
    }
}

class General extends Compartment {
    public String notice() {
        return "This is General Compartment. Open for all passengers.";
    }
}

class Luggage extends Compartment {
    public String notice() {
        return "This is Luggage Compartment. Only luggage allowed here.";
    }
}

// Test 
class TestCompartment {
    public static void main(String[] args) {
        Compartment[] comps = new Compartment[10];
        Random rand = new Random();
        
        for(int i = 0; i < 10; i++){
            int n = rand.nextInt(4) + 1; // 1 to 4 random number
            
            if(n == 1)
                comps[i] = new FirstClass();
            else if(n == 2)
                comps[i] = new Ladies();
            else if(n == 3)
                comps[i] = new General();
            else
                comps[i] = new Luggage();
        }
        
        // Polymorphic behavior check
        System.out.println("Randomly Generated 10 Compartments:\n");
        for(int i = 0; i < 10; i++){
            System.out.println("Compartment " + (i+1) + ": " + comps[i].notice());
        }
    }
}