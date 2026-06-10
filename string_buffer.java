public class string_buffer {
    public static void main(String[] args) {
      StringBuffer sb = new StringBuffer("Hello");
    //methods of stringbuffer
      // sb.append("bye");
      // sb.delete(0,5);
      // sb.insert(1,"b");
      // sb.reverse();
      sb.capacity();

      System.out.println(sb);
      // initail capacity of stringbuffer is 16.
      // if want the original size ,you do minus the value with 16.
      System.out.println(sb.capacity()-16);
    }
}
