public class Complex {
    double re;
    double im;

    public double getIm() {
        return im;
    }

    public double getRe() {
        return re;
    }

    Complex fix() {
        if (Double.isNaN(this.re) || Double.isNaN(this.im)) {
            throw new RuntimeException("Your Complex has \"NaN\" fields!");
        } else if (Double.isInfinite(this.re) || Double.isInfinite(this.im)) {
            throw new RuntimeException("Your Complex has \"Infinite\" fields!");
        }
        return this;
    }

    double abs() {
        return Math.sqrt(this.re * this.re + this.im * this.im);
    }

    double arg() {
        return Math.atan2(this.im, this.re);
    }

    Complex() {
        this.re = 0;
        this.im = 0;
    }

    Complex(double a, double b) {
        this.re = a;
        this.im = b;
        this.fix();
    }

    static Complex add(Complex c1, Complex c2) {
        return new Complex(c1.re + c2.re, c1.im + c2.im);
    }

    void add(Complex c1) {
        this.re += c1.re;
        this.im += c1.im;
    }

    static Complex sub(Complex c1, Complex c2) {
        return new Complex(c1.re - c2.re, c1.im - c2.im);
    }
    void sub(Complex c1) {
        this.re -= c1.re;
        this.im -= c1.im;
    }

    static Complex mul(Complex c1, Complex c2) {
        return new Complex(c1.re * c2.re - c1.im * c2.im, c1.re * c2.im + c1.im * c2.re);

    }

    static Complex mul(Complex c1, double n) {
        return new Complex(c1.re * n, c1.im * n);

    }

    static Complex mul(Complex c1, int n) {
        return new Complex(c1.re * n, c1.im * n);

    }

    static Complex div(Complex c1, Complex c2) {
        Complex z = new Complex((c1.re * c2.re + c1.im * c2.im) / (c2.re * c2.re + c2.im * c2.im), (c1.im * c2.re - c1.re * c2.im) / (c2.re * c2.re + c2.im * c2.im)).fix();
        z.fix();
        return z;
    }

    static Complex div(Complex c1, double n) {
        Complex z = new Complex(c1.re / n, c1.im / n);
        z.fix();
        return z;
    }

    static Complex div(Complex c1, int n) {
        Complex z = new Complex(c1.re / n, c1.im / n);
        z.fix();
        return z;
    }

    @Override
    public String toString() {
        return (this.re + " + " + this.im + "i");
    }
}
