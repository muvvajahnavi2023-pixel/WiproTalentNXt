import com.automobile.twowheeler.Hero;
import com.automobile.twowheeler.Honda;
import com.automobile.fourwheeler.Logan;
import com.automobile.fourwheeler.Ford;

public class TestAllVehicles {
    public static void main(String[] args) {

        System.out.println("---- Two Wheelers ----");
        Hero hero = new Hero("Splendor", "KA01AB1234", "Ravi", 60);
        System.out.println("Model: " + hero.getModelName() + ", Speed: " + hero.getSpeed());
        hero.radio();

        Honda honda = new Honda("Activa", "KA02CD5678", "Priya", 55);
        System.out.println("Model: " + honda.getModelName() + ", Speed: " + honda.getSpeed());
        honda.cdplayer();

        System.out.println("\n---- Four Wheelers ----");
        Logan logan = new Logan("Logan", "KA03EF9012", "Suresh", 120);
        System.out.println("Model: " + logan.getModelName() + ", Speed: " + logan.speed());
        logan.gps();

        Ford ford = new Ford("Figo", "KA04GH3456", "Anita", 130);
        System.out.println("Model: " + ford.getModelName() + ", Speed: " + ford.speed());
        ford.tempControl();
    }
}
