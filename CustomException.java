import java.util.Scanner;

class MyException extends Exception
{
public  MyException(String msg){
    super(msg);
}
}
public class CustomException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        System.out.println("enter a string");
        String password = sc.next() ;
        try{
            if(password.length() <= 3){
                throw new MyException("Error:length should be > 5" ) ;
            } 
        }
        catch(MyException ex){
            System.err.println(ex);

            
        }
    }
}