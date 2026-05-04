// bad example of Liskov Substitution
// Subclasses must be replaceable for their parent classes without breaking the program

class Bird{
    public void fly(){};
}
class Ostrich extends Bird{
    // but ostrich can't fly
}


// god example
interface Flyable{
    public void fly();
}
class Bird2{
    public void eat(){}
}
class Ostrich2 extends Bird{
    //
}
class Sparow extends Bird implements Flyable{
    //
}

public class LSP {
    public static void main(String[] args) {
        
    }
}