class Wallet implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Wallet");
    }
}