public class wrapper {
    public static void main(String[] args) {
         int x = 100;
         // boxing the value(Wrapping into class-object)
         Integer obj = Integer.valueOf(x);
         System.out.println(obj);
         System.out.println(obj.toString());
        //  System.out.println(x.toString()); ❌ not possible in primitive datatype.
     
        //  unboxing the value(Wrapping back into primitive datatype)
        int x2 = obj.intValue();
        System.out.println(x2);
    }
}
