
public class String_RevPrbm {
    public static void main(String[]args){
    //   String  s = "we love java";
    //    String rev =" ";
    //   String arr[] = s.split(" ");
    //   System.out.println(Arrays.toString(arr));
    //   for(String words : arr){
    //     for(int i = words.length()-1;i>=0;i--){
    //         rev = rev + words.charAt(i);
    //     }
    //     rev += " ";
    //   }
    //   System.out.println(rev);
      
      String g="balu good";
      String [] words=g.split(" ");
      for(int i=0;i<words.length;i++){
        for(int j=words[i].length()-1;j>=0;j--){
            System.out.print(words[i].charAt(j));


        }
        System.out.print(" ");
      }


    }
}
