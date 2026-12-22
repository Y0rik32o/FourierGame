import java.awt.*;
import java.nio.file.Path;

public class Asset {
    String name;
    String path;
    //AssetFrame.;
    double x=960;
    double y=540;

    public Asset(){
    };
    public void setPath(String path) {
        this.path = path;
    }

    public Asset(String name){
        this.name = name;
        //this.path = new Path("out");
    }
    public void draw(Graphics g){
        Graphics2D g2 = (Graphics2D) g;
        //g2.draw();
    }
}
