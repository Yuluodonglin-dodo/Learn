package FinalTest;

public class Circle {
    private double r;
    private final double PI=3.14;

    public Circle(){

    }
    public Circle(double r){
        this.r=r;
    }

    public double getR() {
        return r;
    }

    public void setR(double r) {
        this.r = r;
    }

    public double getArea(){
        return PI*r*r;
    }
    public double getcc(){
        return 2*PI*r;
    }
}
