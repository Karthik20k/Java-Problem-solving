public class Addnumber_in_String {
    public static void main(String[] args) {
        String s = "j5a4v6a";
        int sum = 0; 
        for(int i = 0 ;i<s.length();i++){
          char ch =s.charAt(i);
           if(ch >= '0' && ch <= '9'){
            sum+=(ch-48);
           }
        }
        System.out.println(sum);
    }
}
