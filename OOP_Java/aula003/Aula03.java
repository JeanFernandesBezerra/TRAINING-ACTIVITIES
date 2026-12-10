package aula003;

public class Aula03 {
    public static void main(String[] args){
        Pen c1 = new Pen();
        c1.model = "bic cristal";
        c1.color = "red";
        //c1.nib = 0.5f;
        c1.cartidge = 80;
        c1.covered = true;
        c1.status();
        c1.scribble();
    }
}
