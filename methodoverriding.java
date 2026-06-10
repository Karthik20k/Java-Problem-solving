class mother{
    void dance(){
        System.out.println("LIKE FOLKS");
    }
}
class daughter extends mother {
    void dance(){
        System.out.println("LIKE CLASSICAL");
    }
}

public class methodoverriding {
    public static void main(String[] args) {
        
        mother m = new daughter(); // upcasting
        m.dance();
    }
}
