package aula002;

public class Pen {
    String model;
    String color;
    float nib;
    int cartidge;
    boolean covered;

    void status(){
        System.out.println("Model: "+ this.model);
        System.out.println("A pen " + this.color);
        System.out.println("Nib: "+ this.nib);
        System.out.println("Cartidge: "+ this.cartidge);
        System.out.println("it's covered " + this.covered);
    }

    void scribble(){
        if (this.covered == false){
            System.out.println("Do Scribble");
        }else{
            System.out.println("Don't scribble");
        }
    }

    void cover(){
        this.covered = true;
    }

    void uncover(){
        this.covered = false;
    }
}
