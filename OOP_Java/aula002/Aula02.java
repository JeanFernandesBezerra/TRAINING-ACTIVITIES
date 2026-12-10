package aula002;

public class Aula02 {
    public static void main(String[] args){
        Pen c1 = new Pen();
        c1.color = "Blue";
        c1.nib = 0.5f;
        c1.cover();

        c1.scribble();
        c1.status();

        System.out.println();

        Pen c2 = new Pen();
        c2.model = "HostNet";
        c2.color = "black";
        c2.uncover();

        c2.scribble();
        c2.status();
    }
}
