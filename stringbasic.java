public class stringbasic {
    public static void main(String[] args){
        // String s1 = "Hello";
        // String s2 = "Hi";
        // String s3 = "Hello";
        // // comparing the string
        // System.out.println(s1 == s2);  // compares the reference of the string
        // System.out.println(s1 == s3);  // compares the reference of the string
        // System.out.println(s1.equals(s3));  // compares the content of the string

    // reverse a string
        // String s = "karthik";
        //  String rev = " ";
        // for(int i = s.length()-1;i>=0;i--){
        //     rev = rev + s.charAt(i);
        // }
        // System.out.println(rev);
    

    //reverse using array 
        String s = "karthik";
        char [] ch = s.toCharArray();
         String rev = " ";
        for(int i = s.length()-1;i>=0;i--){
            rev = rev + ch[i];
        }
        System.out.println(rev);
    }
}
