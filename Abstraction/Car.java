public class Car implements Vehicle, FourWheeler {

    @Override
    public void message() {
        Vehicle.super.message();
        System.out.println("Inside Car");
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.message();
    }
}
