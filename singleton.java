 public class singleton {

    public static singleton instance;

    private singleton(){
        System.out.println("Constructor called");
    }
    public static singleton getInstance(){
        if(instance == null){
            instance = new singleton();
        }
        return instance;
    }
    public static void main(String [] abc){
       singleton s = singleton.getInstance();
       System.out.println(s);
    }
}
