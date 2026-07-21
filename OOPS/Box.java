public class Box {
    double width;
    double height;
    double depth;
    
    // Parameterized constructor
    public Box(double width, double height, double depth){
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
    
    // Method to return volume
    public double getVolume(){
        return width * height * depth;
    }
    
    public static void main(String[] args) {
        // Create object and test
        Box b1 = new Box(10.0, 5.0, 2.5);
        System.out.println("Box 1 Dimensions: " + b1.width + " x " + b1.height + " x " + b1.depth);
        System.out.println("Volume of Box 1: " + b1.getVolume());
        
        Box b2 = new Box(3.0, 4.0, 5.0);
        System.out.println("\nBox 2 Dimensions: " + b2.width + " x " + b2.height + " x " + b2.depth);
        System.out.println("Volume of Box 2: " + b2.getVolume());
    }
}