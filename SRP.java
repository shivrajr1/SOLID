// bad example of single responsibility
// one class take multiple responsibility and we nee one reason to change 

class Employee{
    public void fetchDb(){}
    public void report(){}
}

// bad example of single responsibility
// split responsibility

class FetchDb{
    public void fetchDb(){}
}
class Report{
    public void report(){}
}
class Employee2{
    // use here FetchDb and Report
}

public class SRP{
    public static void main(String args[]){
        
    }
}