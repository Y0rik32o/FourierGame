import java.awt.*;
import java.util.ArrayList;
import java.util.Vector;
import java.util.function.Function;

public class MathUtils {
    public static double segmentLength(Pt A, Pt B){
        double dx = B.getX()-A.getX();
        double dy = B.getY()-A.getY();
        return Math.sqrt(dx*dx+dy*dy);
    }
    public static double scalarProd(Pt A,Pt A1, Pt B,Pt B1){
        double Ax = A1.getX()-A.getX();
        double Ay = A1.getY()-A.getY();
        double Bx = B1.getX()-B.getX();
        double By = B1.getY()-B.getY();
        return Ax*Bx+Ay*By;
    }
    public static double distanceToSegment(Pt A, Pt B, Pt M){
        double denom = scalarProd(A,B,A,B);
        if (denom<=1e-10){
            return segmentLength(A,M);
        } else {
            double num = scalarProd(A,M,A,B);
            double t = Math.min(1,Math.max(0,num/denom));
            Pt C = new Pt(A.getX()+t*(B.getX()-A.getX()),A.getY()+t*(B.getY()-A.getY()));
            return segmentLength(M,C);
        }
    }
    public static Pt[] interpolate(ArrayList<Pt> pts, int steps){
        int N =  pts.size();
        double[] len = new double[N+1];
        len[0] = 0;
        for (int i=0;i<N;i++){
            len[i+1] = len[i] + segmentLength(pts.get(i),pts.get((i+1)%N));
        }
        for (int i=0;i<=N;i++){
            len[i] /= len[N];
        }

        Pt[] out = new Pt[steps];
        for (int j=0;j<steps;j++){
            double t = (j+0.0) / steps;
            for (int k=0; k<N;k++){
                if (len[k]<=t && t<=len[k+1]){
                    double l0 = len[k];
                    double l1 = len[k+1];
                    double u = 0;
                    if (l1-l0>1e-8){
                        u = (t-l0)/(l1-l0);
                    }
                    Pt p0 = pts.get(k);
                    Pt p1 = pts.get((k+1)%N);
                    out[j] = new Pt(p0.getX()*(1-u)+p1.getX()*u,p0.getY()*(1-u)+p1.getY()*u);
                    break;
                }
            }
        }
        return out;
    }
    public static Rectangle rect (int x1, int y1, int x2, int y2){
        int xa = Math.min(x1,x2);
        int ya = Math.min(y1,y2);
        int xb = Math.max(x1,x2);
        int yb = Math.max(y1,y2);
        return new Rectangle(xa,ya,xb-xa,yb-ya);
    }
    public static FreqComponent[] interpolation(Complex[] A, Complex[] B, int time, int period, Function<Vector<Double>,Double> f, int M){
        int lenA = A.length-1;
        int lenB = B.length-1;
        FreqComponent[] outs = new FreqComponent[M];
        for (int i=0;i<2000;i++){
            Complex a = A[lenA];
            if (i<=lenA){
                a = A[i];
            }
            Complex b = B[lenB];
            if (i<=lenB){
                b = B[i];
            }
            FreqComponent out = new FreqComponent();
            outs[i] = new FreqComponent(new Complex(Interpolations.calculate(a.re,b.re,time,period,f),Interpolations.calculate(a.im,b.im,time,period,f)),i);

       }
       return outs;
    }
}
