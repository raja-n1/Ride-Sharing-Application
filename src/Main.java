public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer(
                101,
                "Raja",
                "raja@gmail.com",
                "9876543210");

        Driver driver = new Driver(
                201,
                "Rahul",
                "9876500000");

        Bike bike = new Bike("KA01AB1234", "Black");
//        Vehicle auto = new Auto("KA02CD5678", "Yellow");
        Vehicle cab = new Cab("KA03EF9012", "White");

        PaymentGateway upi = new UPI();
//        PaymentGateway wallet = new Wallet();
//        PaymentGateway card = new Card();

        System.out.println("\n");
        customer.bookRide(bike);
        driver.displayDriver();
        driver.acceptRide();
        customer.makePayment(upi, 120);
        System.out.println("Thanks for the ride!");

//
//        System.out.println();

//        System.out.println("\n");
//        customer.bookRide(auto);
//        driver.acceptRide();
//        customer.makePayment(wallet, 180);
//          System.out.println("Thanks for the ride!");
//
//        System.out.println();
//
//        System.out.println("\n");
//        customer.bookRide(cab);
//        driver.acceptRide();
//        customer.makePayment(card, 350);
//        System.out.println("Thanks for the ride!");
//        ((Cab) cab).chargeVehicle();
    }
}