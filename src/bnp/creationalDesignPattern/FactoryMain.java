package bnp.creationalDesignPattern;

public class FactoryMain {
   public static void main(String[] args) {
        PaymentService paymentService=new PaymentService();
        paymentService.makePayment("UPI");
    }
}

interface Payment{

    void pay();
}

class CreditCardPayment implements Payment{

    @Override
    public void pay() {
        System.out.println(
                "Paid using credit card"
        );
    }
}
class UpiPayment implements Payment{

    @Override
    public void pay() {
        System.out.println(
                "paid using debit card"
        );
    }
}

class NetBankingPayment implements Payment{

    @Override
    public void pay() {
        System.out.println(
                "Paid using Net Banking"
        );
    }
}

class PaymentFactory {

    public static Payment getPayment(String type) {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Payment type cannot be null");
        }

        switch (type.toUpperCase()) {

            case "UPI":
                return new UpiPayment();

            case "CARD":
                return new CreditCardPayment();

            case "NETBANKING":
                return new NetBankingPayment();

            default:
                throw new IllegalArgumentException(
                        "Invalid payment type");
        }
    }
}

 class PaymentService {

    public void makePayment(String type) {

        Payment payment = PaymentFactory.getPayment(type);

        payment.pay();
    }
 }