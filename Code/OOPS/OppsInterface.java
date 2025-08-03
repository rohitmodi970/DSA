public class OppsInterface {
    public static void main(String[] args) {
        Queen q = new Queen();
        q.moves();
        Bear b = new Bear();
        b.Carnivoreexample();
        b.Herviboreexample();
    }
}


interface ChessPlayer{
    void moves();

}

class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("up , down ,left,right,diagonal(in all 4 direction)");
    }
}

class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("up,down,left,right");
    }
}


//mulltiple Inheritance
interface Hervibore{
    void Herviboreexample();
}
interface Carnivore{
    void Carnivoreexample();
}

class Bear implements Hervibore,Carnivore{
    public void Herviboreexample(){
        System.out.println(" Lions, wolves, tigers, and many birds of prey. ");
    }
    public void Carnivoreexample(){
        System.out.println("Cows, rabbits, elephants, and many insects. ");
    }
}