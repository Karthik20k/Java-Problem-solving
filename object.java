class person{
    String name;
    int age;
}

public class object {
    public static void main(String[] args) {
        person p1 = new person();
        p1.name = "kaxz";
        p1.age = 21;
        System.out.println(p1.name);
        System.err.println(p1.age);
        System.err.println(p1);
    }
}
