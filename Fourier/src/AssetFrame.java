import java.util.Arrays;
import java.util.Comparator;

public class AssetFrame {
    String assetName;
    String frameName;
    public static int harmonicCount = 2000;
    private FreqComponent[] fcsAmp = new FreqComponent[harmonicCount];
    boolean dirtyAmpFlag = true;
    public FreqComponent[] fcsFreq = new FreqComponent[harmonicCount];

    AssetFrame(){
    }
    AssetFrame(String assetName, String frameName){
        this.assetName=assetName;
        this.frameName=frameName;
    }
    void updateFcsAmp(){
        if (dirtyAmpFlag) {
            this.fcsAmp = fcsFreq.clone();
            Arrays.sort(this.fcsAmp, this.compByAmp);
            dirtyAmpFlag = false;
        }
    }
    public FreqComponent[] getFcsAmp(){
        updateFcsAmp();
        return fcsAmp;
    }
    public void setFcsAmp(FreqComponent[] fcsAmp){
        this.fcsAmp = fcsAmp;
    }
    public void setFreqAmp(FreqComponent fc, int i){
        updateFcsAmp();
        this.fcsFreq[this.fcsAmp[i].getFreq()] = fc;
        this.dirtyAmpFlag = true;
    }
    Comparator<FreqComponent> compByAmp = new Comparator<FreqComponent>() {
        @Override
        public int compare(FreqComponent fc1, FreqComponent fc2) {
            if (fc1 == null && fc2 == null){
              return 0;
            } else if (fc1 == null){
                return 1;
            } else if (fc2 == null){
                return -1;
            }

            return Double.compare(fc2.getAmp().abs(), fc1.getAmp().abs());
        }
    };
    Comparator<FreqComponent> compByFreq = new Comparator<FreqComponent>() {
        @Override
        public int compare(FreqComponent fc1, FreqComponent fc2) {

            return Integer.compare(fc1.getFreq(), fc2.getFreq());
        }
    };


    void setFcs(FreqComponent[] fcs){
        int lenFcs = fcs.length;
        FreqComponent[] newFcs = new FreqComponent[harmonicCount];
        for (int i = 0; i < harmonicCount; i++) {
            newFcs[i] = new FreqComponent(new Complex(),i);
            if (i < lenFcs && fcs[i] != null){
                newFcs[i] = fcs[i];
            }
        }
        this.fcsFreq = newFcs.clone();
        Arrays.sort(this.fcsFreq, this.compByFreq);
        this.dirtyAmpFlag = true;
    }
    void setFreq (FreqComponent fc){
        this.fcsFreq[fc.getFreq()] = fc;

    }
}
