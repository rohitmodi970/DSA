import org.w3c.dom.ls.LSOutput;

public class OppsInheritance {
    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();
        shark.breathe();
        shark.swim();


        Dog dobby = new Dog();
        dobby.breed = "German Shepherd";
        dobby.legs = 4;
        dobby.eat();
        System.out.println(dobby.legs);
        System.out.println(dobby.breed);


    }
}

class Animal {
    String color;
    void eat(){
        System.out.println("Eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}


class Mammals extends Animal{
    int legs;
    void walk(){
        System.out.println("Walks");
    }
}


class Dog extends Mammals{
    String breed;

}
class Bird extends Animal{
    void fly(){
        System.out.println("Fly");
    }
}

class  Fish extends Animal{
    int fins;
    void swim(){
        System.out.println("swims in water");
    }

}
