class animal{
    void eat(){
      System.out.println("Eating");
    }
}

class dog extends animal{
    void bark(){
        System.out.println("Barking");
    }
}
class puppy extends dog{
    void play(){
        System.out.println("Playing");
    }
}
public class Multilevel{
    public static void main(String[] args) {
         animal a = new animal();
        a.eat();
        // parent can't access child
        // a.bark();
        // a.play();
        dog d = new dog();
        d.eat();
        d.bark();
        // parent can't access child
        // d.play();
        puppy p= new puppy();
        //child can access parent class
        p.eat();
        p.bark();
        p.play();

    }
}