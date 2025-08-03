package Assignment;

import java.util.Scanner;

public class Problems {
    public static void main(String[] args) {
        Complex c = new Complex(4,5);
        Complex d = new Complex(9,4);
        c.printComplex();
        d.printComplex();
        Complex e = Complex.add(c,d);
        Complex f = Complex.difference(c,d);
        Complex g = Complex.product(c,d);
        e.printComplex();
        f.printComplex();
        g.printComplex();
    }
}
class Complex{
    double real;
    double imaginary;

    public Complex(double real,double imaginary ){
        this.real = real;
        this.imaginary = imaginary;

    }
    public static Complex add(Complex a , Complex b){
        return  new Complex((a.real+b.real),(a.imaginary+b.imaginary));

    }
    public static Complex difference(Complex a , Complex b){
        return  new Complex((a.real-b.real),(a.imaginary-b.imaginary));

    }
    public static Complex product(Complex a , Complex b){
        return  new Complex((a.real*b.real),(a.imaginary*b.imaginary));

    }

    public void printComplex(){
        if (real ==0 && imaginary!=0) System.out.println(imaginary+"i");
        else if (imaginary ==0 && real!=0) System.out.println(real);
        else System.out.println(real+"+"+imaginary+"i");
    }
}



