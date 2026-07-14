class Card implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Card");
    }
}