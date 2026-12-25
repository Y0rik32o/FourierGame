import java.util.ArrayList;

public class FourierTransform {
    Complex[] Fourier(Pt[] pt){
        int N = pt.length;
        Complex[] z = new Complex[N];
        for (int i=0;i<N;i++){
            z[i] = pt[i].getZ();
        }
        Complex[] Z = new Complex[N];
        for (int k=0; k<N;k++){
            Z[k] = new Complex();
            for (int t=0; t<N;t++){
                double angle = -2*Math.PI*k*t/N;
                Complex c = new Complex(Math.cos(angle),Math.sin(angle));
                Z[k].add(Complex.mul(c,z[t]));
            }
            Z[k] = Complex.div(Z[k],N);
        }
        return Z;
    }

    FreqComponent[] invFourier(Complex[] complexes, int M){
        if (M<1){
            throw new RuntimeException("You can't choose less than 1 number!");
        } else if(M>complexes.length){
            throw new RuntimeException("You can't choose more than list has!");
        }

        ArrayList<Complex> cs = new ArrayList<>();
        ArrayList<Double> abss = new ArrayList<>();
        for (Complex complex : complexes) {
            cs.add(complex);
            abss.add(complex.abs());
        }

        FreqComponent[] out = new FreqComponent[M];
        for (int i=0;i<M;i++){
            double max = -1;
            int maxIndex = -1;
            for (int j=0;j<complexes.length;j++){
                if (abss.get(j)>max){
                    max=abss.get(j);
                    maxIndex = j;
                }
            }
            out[i] = new FreqComponent(cs.get(maxIndex),maxIndex);
            abss.set(maxIndex,Double.NEGATIVE_INFINITY);
        }
        return out;
    }
}
