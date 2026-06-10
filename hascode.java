import java.util.Scanner;

public class hascode {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int line = 1;
       while(sc.hasNext())
       {
           String input = sc.nextLine();
           System.out.println(line + ": " + input);
           line++;
       }
    }
}
