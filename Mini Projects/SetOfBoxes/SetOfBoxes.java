import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

class Box implements Comparable<Box> {
    private double length;
    private double width;
    private double height;

    public Box(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public double getVolume() {
        return length * width * height;
    }

    // Two boxes are "same" when their volumes are equal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Box)) return false;
        Box other = (Box) obj;
        return Math.round(this.getVolume() * 100.0) == Math.round(other.getVolume() * 100.0);
    }

    @Override
    public int hashCode() {
        return Long.hashCode(Math.round(getVolume() * 100.0));
    }

    // Used so a TreeSet keeps boxes ordered by (and de-duplicated by) volume
    @Override
    public int compareTo(Box other) {
        long v1 = Math.round(this.getVolume() * 100.0);
        long v2 = Math.round(other.getVolume() * 100.0);
        return Long.compare(v1, v2);
    }

    @Override
    public String toString() {
        return String.format("Length =%.1f Width =%.1f Height =%.1f Volume =%.2f",
                length, width, height, getVolume());
    }
}

public class SetOfBoxes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Box> boxSet = new TreeSet<>();

        System.out.println("Enter the number of Box");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter the Box " + i + " details");

            System.out.println("Enter Length");
            double length = Double.parseDouble(sc.nextLine().trim());

            System.out.println("Enter Width");
            double width = Double.parseDouble(sc.nextLine().trim());

            System.out.println("Enter Height");
            double height = Double.parseDouble(sc.nextLine().trim());

            Box box = new Box(length, width, height);
            boxSet.add(box); // duplicate volumes are silently rejected by the Set
        }

        System.out.println("Unique Boxes in the Set are");
        for (Box b : boxSet) {
            System.out.println(b);
        }

        sc.close();
    }
}
