package aula003;

public class Pen {
    public String model;
    public String color;
    private float nib;
    protected int cartidge;
    protected boolean covered;

    public void status(){
        System.out.println("Model: "+ this.model);
        System.out.println("A pen " + this.color);
        System.out.println("Nib: "+ this.nib);
        System.out.println("Cartidge: "+ this.cartidge);
        System.out.println("it's covered " + this.covered);
    }

    public void scribble(){
        if (this.covered == false){
            System.out.println("Do Scribble");
        }else{
            System.out.println("Don't scribble");
        }
    }

    protected void cover(){
        this.covered = true;
    }

    protected void uncover(){
        this.covered = false;
    }
}
