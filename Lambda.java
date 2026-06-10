interface operation{
    void multipy();
}
interface operation1{
    void division(int a,int b);
}
class Lambda{
    public static void main(String[] args) {
        operation o = () ->{
            System.out.println("Multipy " + (2*7));
        };
        o.multipy();
        
        operation1 o1 = (a,b)->{
            System.out.println("Division " + (a/b));
        };
        o1.division(8,4);

    }
}