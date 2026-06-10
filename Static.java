public class Static {
    static String moviename;
    static int total;
    public static void main(String[] args) {
        System.out.println(moviename);
        System.out.println(total);

        System.out.println(Static.moviename);

        Static MOVIE = new Static();
        System.out.println(MOVIE.moviename);
    }
}
