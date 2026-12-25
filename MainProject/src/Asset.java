import java.nio.file.Path;

public class Asset {
    String name;
    String path;
    ;
    public Asset(String name){
        this.name = name;
        this.path = new Path("out");
    }
}
