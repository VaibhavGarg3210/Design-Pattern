package low_level;

/**
 * @author vaibhav
 * @description basic code for understanding Strategy Design Pattern
 * 
 * @defination - When we have multiple ways to perform a task like payments, using if-else becomes messy. 
 * So we use Strategy pattern to encapsulate each behavior into separate classes.
 */
public class Strategy {

	public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        context.setStrategy(new CreditCardPayment());
        context.pay(1000);

        context.setStrategy(new UpiPayment());
        context.pay(500);

        context.setStrategy(new PaypalPayment());
        context.pay(2000);
    }
	
}

/**
 * Not scalable
 * Hard to maintain
 * Violates Open/Closed Principle
 */
class PaymentService {
	public void pay(String type) {
		if (type.equals("credit")) {
			System.out.println("Paid using Credit Card");
		} else if (type.equals("upi")) {
			System.out.println("Paid using UPI");
		} else if (type.equals("paypal")) {
			System.out.println("Paid using PayPal");
		}
	}
}
/**
 * stategy interface
 
public interface PaymentStrategy {
	void pay(int amount);
}
*/
//Split behaviour into class

//Concrete Strategies
class CreditCardPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class UpiPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

class PaypalPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}

//Context Class

class PaymentContext {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void pay(int amount) {
        strategy.pay(amount);
    }
}



