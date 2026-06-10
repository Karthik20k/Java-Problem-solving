class parent{
    void behaviour(){
        System.out.println("I can jump");
    }
}
class child extends parent{
    @Override
    void behaviour(){
        super.behaviour();
        System.out.println("I can run");
    }
}

public class override {
    public static void main (String[] abc){
        child c = new child();
        c.behaviour();
    }
}
