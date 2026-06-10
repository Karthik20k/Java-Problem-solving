class Father{
   double money = 10000;
   String scooty = "Activa";
}

class Daugther extends Father{
    String phone = "iphone";
    boolean hasBf= true;
}




public class Single_inherit {
    public static void main(String[] args) {
        
       Father f = new Father();
       Daugther d = new Daugther();
       System.out.println(d.money);
       System.out.println(d.scooty);
       System.out.println(d.hasBf);
       System.out.println(d.phone);
    //    parent class can't access child class it will throw an error
    //    System.out.println(f.phone);
    System.out.println(f.money);
    System.out.println(f.scooty);
    }
    
}
