class abc{
       abc(){
        this("karthik", 21);
        System.out.println("HI");
       }
       abc(int a){
       System.out.println("BYE");
       }
       abc(String x , int b){
        this(20);
        System.out.println("HEY");
       }
}
public class constructor_chaining {
    public static void main(String[] args) {
        abc ob1=new abc();
    }
}
