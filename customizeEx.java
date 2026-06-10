class KarthikException extends Exception {
    public KarthikException(String message){
        super(message);
    }
   
}
public class customizeEx{
    public static void main(String[] args) throws KarthikException {
        
        int age = 10;
        System.out.println("Hi");
        
        try {
            if(age>21){
                System.out.println("Show ur licsence"); 
        } 
        throw new KarthikException("You are too young to drive");
    }
        catch (KarthikException e) {
            System.out.println(e);
        }
    }
}
