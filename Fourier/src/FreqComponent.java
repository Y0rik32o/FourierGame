public class FreqComponent {
    Complex amp;
    int freq;

    public FreqComponent(){
        this.amp=new Complex();
        this.freq=0;
    }
    public FreqComponent(Complex amp,int freq){
        this.amp=amp;
        this.freq=freq;
    }
    public void setAmp(Complex amp) {
        this.amp = amp;
    }
    public void setFreq(int freq) {
        this.freq = freq;
    }
    public Complex getAmp() {
        return amp;
    }
    public int getFreq() {
        return freq;
    }
    @Override
    public String toString() {
        return "FreqComponent{" +
                "amp=" + amp +
                ", freq=" + freq +
                '}';
    }
}
