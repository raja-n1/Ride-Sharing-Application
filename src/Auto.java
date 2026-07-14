class Auto extends Vehicle {
    public Auto(String vehicleNumber, String color) {
        super(vehicleNumber, color);
    }

    void ride() {
        System.out.println("Auto Ride");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Color : " + color);
    }
}