import java.awt.geom.AffineTransform;

public class Pt{
    Complex z;
    Pt(){
        this.z = new Complex();
    }
    Pt(double x, double y){
        this.z = new Complex(x,y);
    }
    public double getX() {
        return z.re;
    }
    public double getY() {
        return z.im;
    }

    public Complex getZ() {
        return z;
    }

    public void setX(double x) {
        this.z.re = x;
    }
    public void setY(double y) {
        this.z.im = y;
    }

    public Pt transform(AffineTransform a){
        double x = this.getX();
        double y = this.getY();
        return new Pt(x*a.getScaleX()+y*a.getShearX()+a.getTranslateX(),y*a.getScaleY()+x*a.getShearY()+a.getTranslateY());

    }
}
