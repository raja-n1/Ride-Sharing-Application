class Bike extends Vehicle {
    public Bike(String vehicleNumber, String color) {
        super(vehicleNumber, color);
    }

    void ride() {
        System.out.println("Bike Ride");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Color : " + color);
    }
}