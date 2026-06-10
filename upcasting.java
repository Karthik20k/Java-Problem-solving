class indravarma{
void confess(){
    System.out.println("I am waste without Bheema");
}
}
class Raju extends indravarma{

    void aboutraju(){
        System.out.println("I do support Bheema");
    }
}
class Bolu extends indravarma{
    void boluSaid(){
        System.out.println("I do whatever kalia tell");
    }
}

public class upcasting {
    public static void main(String[] args) {
        
        indravarma i = new Raju();
        //  parent can't access child 
        // i.aboutraju();
        i.confess();
        indravarma i2 = new Bolu();
        i2.confess();
        //  parent can't access child 
        // i2.bolusaid();
      
    }
}
