public class OppsSuper {
    public static void main(String[] args) {
    Horses h = new Horses();
        System.out.println(h.color);
    }
}

class Animal1{
    String color;
    Animal1(){
        System.out.println("Animal1 constructor is called");
    }
}

class Horses extends Animal1{
    Horses() {
//        super();
        super.color = "brown";
        System.out.println("horse constructor is called");
    }
}