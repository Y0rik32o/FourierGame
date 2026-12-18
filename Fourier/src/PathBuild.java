import java.awt.geom.Path2D;

public class PathBuild {
    public static Path2D createPath(FreqComponent[] fcs, int M, int steps){
        Complex[] points = new Complex[steps];
        for (int step=0;step<steps;step++){
            double t = (step+0.0)/steps;
            double dAngle = 2*Math.PI*t;
            points[step] = new Complex();
            for (int i = 0; i<M; i++){
                FreqComponent fc = fcs[i];
                double angle = dAngle*fc.getFreq();
                points[step].add(Complex.mul(new Complex(Math.cos(angle),Math.sin(angle)),fc.getAmp()));
            }
        }

        Path2D.Double curve = new Path2D.Double();
        curve.moveTo(points[0].re,points[0].im);
        for (int j=1;j<steps;j++){
            curve.lineTo(points[j].re,points[j].im);
        }
        curve.closePath();
        return curve;
    }
}
