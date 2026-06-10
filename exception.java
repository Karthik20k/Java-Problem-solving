public class exception {
    public static void main(String[] args) {
        System.out.println("Start");
        String s = null;
        int[] arr = {1,2,3,4,5};
        try{
            System.out.println(10/0);
        }
        catch(ArithmeticException e){
           System.out.println(e);
        }
        try{
            System.out.println(s.toUpperCase());
        }
        catch(NullPointerException e){
            System.out.println(e);
        }
        try{
            System.out.println(arr[6]);
        }
        // catch(ArrayIndexOutOfBoundsException e){
        //     System.out.println(e);
        // }
        catch(Exception e){
            System.out.println("I handled that problem" + e);
        }
        System.out.println(2/2);
        System.out.println(7-8);
        System.out.println("bye");
                                                                                                                                                                                            
    }
}
