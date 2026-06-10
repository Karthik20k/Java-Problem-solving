public class classload {
    static int x = hi();
    public static int hi(){
        return 40+30;
    }  
    static {
        System.out.println(x);
    }
    static{
        System.out.println(b.name
        );
    }
    public static void main(String[] args) {
        System.out.println("Good morning..");
        System.out.println(b.name);
    }
    
}

class b {
    static String name = "lax";
    public static void main(String[] args) {
        System.err.println(name);
    }
}
