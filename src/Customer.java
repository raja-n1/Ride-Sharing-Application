class Customer {

    private int customerId;
    private String customerName;
    private String email;
    private String phoneNumber;

    public Customer(int customerId, String customerName, String email, String phoneNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public void bookRide(Vehicle vehicle) {
        System.out.println("\nCustomer Details");
        System.out.println("Customer ID : " + customerId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Email : " + email);
        System.out.println("Phone : " + phoneNumber);

        System.out.println("Ride Booked Successfully");
        vehicle.ride();
    }

    public void makePayment(PaymentGateway payment, double amount) {
        payment.pay(amount);
    }
}