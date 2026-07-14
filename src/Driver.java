class Driver {

    private int driverId;
    private String driverName;
    private String phoneNumber;

    public Driver(int driverId, String driverName, String phoneNumber) {
        this.driverId = driverId;
        this.driverName = driverName;
        this.phoneNumber = phoneNumber;
    }

    public void acceptRide() {
        System.out.println(driverName + " accepted the ride.");
    }

    public void rejectRide() {
        System.out.println(driverName + " rejected the ride.");
    }

    public void displayDriver() {
        System.out.println("Driver ID : " + driverId);
        System.out.println("Driver Name : " + driverName);
        System.out.println("Phone Number : " + phoneNumber);
    }
}