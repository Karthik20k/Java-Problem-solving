public class Otp {
    public static void main(String[] args) throws InterruptedException {

    int otp = (int) (Math.random()*9000+1000);
    System.out.println( "\t\t\tGenerating OTP...." );
    Thread.sleep(2000);
    System.out.print("\t\t\tYOUR OTP IS" +" "+  otp);
    }
}
