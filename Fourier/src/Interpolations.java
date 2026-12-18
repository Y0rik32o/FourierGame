import java.util.List;
import java.util.Vector;
import java.util.function.Function;

public class Interpolations {
    static double calculate(double a, double b, int t, int period, Function<Vector<Double>,Double> f){
        return f.apply(new Vector<Double>(List.of(a,b,(double) t,(double) period)));
    }
    static Complex calculate(Complex a, Complex b, int t, int period, Function<Vector<Double>,Double> f){
        return new Complex(calculate(a.re,b.re,t,period,f),calculate(a.re,b.re,t,period,f));
    }
    static AssetFrame interpolate(AssetFrame a, AssetFrame b, int t, int period, Function<Vector<Double>,Double> f){
        if (t>=period){
            return b;
        }
        AssetFrame c = new AssetFrame();
        FreqComponent[] fcs = new FreqComponent[AssetFrame.harmonicCount];
        int lena = a.fcsFreq.length;
        int lenb = b.fcsFreq.length;
        for (int i = 0;i<AssetFrame.harmonicCount;i++){
            Complex ai = new Complex();
            Complex bi = new Complex();
            if (i<lena){
                ai = a.fcsFreq[i].getAmp();
            }
            if (i<lenb){
                bi = b.fcsFreq[i].getAmp();
            }
            double deltaAbs = calculate(ai.abs(),bi.abs(),t,period,f);
            double deltaArg = calculate(ai.arg(),bi.arg(),t,period,f);
            Complex ci = new Complex(deltaAbs*Math.cos(deltaArg),deltaAbs*Math.sin(deltaArg));
            c.setFreq(new FreqComponent(ci,i));
        }
        //System.out.println(calculate(0,1,t,period,f));
        return c;
        //NOT CHECKED
    }

    static Function<Vector<Double>,Double> LINEAR = v -> v.get(0) + (v.get(1)-v.get(0))*(v.get(2)/v.get(3));
    //TODO
    static Function<Vector<Double>,Double> CUBIC = v -> v.get(0) + (v.get(1)-v.get(0))*(3*(v.get(2)/v.get(3))*(v.get(2)/v.get(3))-2*(v.get(2)/v.get(3))*(v.get(2)/v.get(3))*(v.get(2)/v.get(3)));
}
