// bad example of open close  
// a class should open for extention but close for modification

class Payment{
    public void makePayment(String type){
        if(type=="credit card"){
            // 
        }else if(type=="upi"){
            //
        }else if(type=="banking"){
            //
        }
    }
}


// good example of open close 

interface PaymentMethod{
    public void process(int amount);
}

// now here we can implement any type method
class Upi implements PaymentMethod{
    @Override
    public void process(int amount) {
        // according
    }
}
class PaymentProcesser{
    private PaymentMethod method;
    private int amount;
    PaymentProcesser(PaymentMethod method,int amount){
        this.method=method;
        this.amount=amount;
    }
    public void processPayment(){
        method.process(amount);
    }
}
public class OCP {
    public static void main(String[] args) {
        
    }
}
