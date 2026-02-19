interface Vehicle {
    void start();
    default void fuelType(){
        System.out.println("Default fuel type: Petrol");
    }
}

class Car implements Vehicle{
    @Override
    public void start() {
        System.out.println("Car starts with a key ignition.");;

        @override
        public void fuelType() {
            System.out.println("Car fuel type: Diesel");
        }
    }
    class Bike implements Vehicle {
        @Override
        public void start() {
            System.out.println("Bike starts with a self-start button.");
        }
    }

    public class InterfaceDemo {
        public static void main(String[] args) {
            Vehicle car = new Car();
            car.start();
            car.fuelType();

            Vehicle bike = new Bike();
            bike.start();
            bike.fuelType();
        }
        }
}