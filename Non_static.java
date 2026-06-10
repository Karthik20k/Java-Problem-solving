class leo{
     void songs(){
        System.out.println( "Naa ready..");
    }
}


public class Non_static {
    static String actor = "VIJAY";
    public static void main(String[] args) {
        System.out.println(actor);
        leo v = new leo();
        v.songs();
       
    }
}
