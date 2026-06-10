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
class puppy extends animal{
    void play(){
        System.out.println("playing");
    }
}

public class hierarchical {
    public static void main(String[] args) {
    animal a = new animal();
    a.eat();
    dog d = new dog();
    // child can access parent but parent can't use child
    d.eat();
    d.bark();
    puppy p = new puppy();
    p.play();
    // in this we can't access another child class coz here all the child class belong to the same parent class
    // p.bark();
    p.eat();
    }
}
