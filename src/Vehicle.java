abstract class Vehicle {
    protected String vehicleNumber;
    protected String color;
    public Vehicle(String vehicleNumber, String color) {
        this.vehicleNumber = vehicleNumber;
        this.color = color;
    }

    abstract void ride();
}