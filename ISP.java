// bad example of multipe behaviour in one inteface 

interface Worker{
    // in this case worker can be robot and robot not eat
    public void eat();
    public void walk();
    public void work();
}

interface Workable{
    public void walk();
    public void work();
}
interface Eatable{
    public void eat();
}
class Human implements Workable,Eatable{
    @Override
    public void walk() {
        
    }
    @Override
    public void work() {
        
    }
    @Override
    public void eat() {
        
    }
}
class Robot implements Workable{
    @Override
    public void walk() {
        
    }
    @Override
    public void work() {
        
    }
}

public class ISP {
        public static void main(String[] args) {
            
        }
}
