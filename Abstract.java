abstract class emp{
    abstract int calculateSalary(int salary) ;
}

class manager extends emp{
    int calculateSalary(int basicsalary) {
        int sal = basicsalary + basicsalary*10/100 ;
        return sal ;
    }
}


 class Trainer extends emp{
 int calculateSalary(int basicsalary) {
        int sal = basicsalary + basicsalary*10/100 ;
        return sal ;
    }

    
}
public class Abstract {
    public static void main(String[] args) {
        emp obj  =new manager() ;
        
      System.out.println(obj.calculateSalary( 5000));
    obj = new Trainer() ;
      
      System.out.println( obj.calculateSalary(40000)) ;
    }
}
