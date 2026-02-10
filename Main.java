//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        CreditCard creditCard = new CreditCard();
        PayPal paypal = new PayPal();
        Bitcoin bitcoin = new Bitcoin("BTC20260210");

        System.out.println("Attempting payment with Credit Card:");
        processor.processPayment(creditCard);

        System.out.println("\nAttempting payment with PayPal:");
        processor.processPayment(paypal);

        System.out.println("\nAttempting payment with Bitcoin:");
        processor.processPayment(bitcoin);
    }
}