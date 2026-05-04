
interface PaymentMethod{
    public void process(int amount);
}

class Upi implements PaymentMethod{
    @Override
    public void process(int amount) {
        // according
    }
}
// bad example of dependency inversion
// a high level module should not depends on low level module, both should depends on abstractions (interfaces) class

class PaymentProcesser1{
    // we should not initialise here method
    private PaymentMethod method=new Upi();
    private int amount;
    PaymentProcesser1(int amount){
        this.amount=amount;
    }
    public void processPayment(){
        method.process(amount);
    }
}

// good example
class PaymentProcesser2{
    // we should not initialise here method
    private PaymentMethod method;
    private int amount;
    PaymentProcesser2(PaymentMethod method,int amount){
        this.method=method;
        this.amount=amount;
    }
    public void processPayment(){
        method.process(amount);
    }
}
public class DIP {
    public static void main(String[] args) {
        
    }
}