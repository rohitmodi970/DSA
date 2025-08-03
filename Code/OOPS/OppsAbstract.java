public class OppsAbstract {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.eat();
        h.walk();
        System.out.println( h.color);
        Chicken chi = new Chicken();
        chi.eat();
        chi.walk();

        Mustang ms = new Mustang();
        //Animalss -> Horse ->Mustang
    }
}

abstract  class Animalss{
    String color ;
    Animalss(){
        System.out.println("Animal constructor called...");
        color = "brown";
    }
    void eat(){
        System.out.println("Animal eats ");
    }
    abstract void walk();
}
class Horse extends Animalss{
    Horse(){
        System.out.println("Horse constructor called....");
    }
    void changecolor(){
        color = "dark brown";
    }
    void walk(){
        System.out.println("Horse Walks on 4 legs");
    }
}

class  Mustang extends Horse{
    Mustang(){
        System.out.println("Mustang constructor called.....");
    }
}

class Chicken extends Animalss{
    void changecolor(){
        color = "Yellow";
    }
    void walk(){
        System.out.println("Chicken walks on 2 legs");
    }
}