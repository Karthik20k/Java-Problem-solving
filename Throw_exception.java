public class Throw_exception {
    public static void m1() throws Exception{
        System.out.println(10/0);
        }
    
    public static void main(String[] args) {
        try {
            m1();
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
