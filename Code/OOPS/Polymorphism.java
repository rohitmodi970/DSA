public class Polymorphism {
    public static void main(String[] args) {
    Calculator calc = new Calculator();
        System.out.println(calc.sum(5,3));
        System.out.println(calc.sum(2.5f,3.5f));
        System.out.println(calc.sum(5,3,8));
    Deer d = new Deer();
    d.eat();
    }

}


class Animals {
    void eat(){
        System.out.println("Eats anything");
    }
}
class Deer extends Animals{
    void eat(){
        System.out.println("eats grass");
    }
}




class  Calculator{
    int sum(int a,int b){
        return a+b;
    }
    float sum(float a,float b){
        return a+b;
    }
    int sum(int a,int b,int c){
        return a+b+c;
    }
}
