class Cab extends Vehicle implements Chargeable {
    public Cab(String vehicleNumber, String color) {
        super(vehicleNumber, color);
    }
    @Override
    void ride() {
        System.out.println("Cab Ride");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Color : " + color);
    }
    @Override
    public void chargeVehicle() {

        System.out.println("Electric Cab is Charging...");
    }
}