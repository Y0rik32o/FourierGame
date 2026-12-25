import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class ExportFile {
    static final int N = 100;
    static final FreqComponent[] fcs = FourierPanel.fourierTransform.invFourier(FourierPanel.fourierTransform.Fourier(MathUtils.interpolate(FourierPanel.pts, Math.max(2000,N))),N);
    public static Path path(String assetName) {
        return Path.of("assets/" + assetName + ".txt");
    }

    public static String lineSubstring(String a, int begIndex, int endIndex){
        String[] b = a.split("\n",-1);
        String[] c = Arrays.copyOfRange(b, begIndex, endIndex);
        return String.join("\n", c);
    }
    public static String lineSubstring(String a, int begIndex){
        return lineSubstring(a, begIndex,a.split("\n",-1).length);
    }
    public static int lineIndex(String a, String sub){
        String[] bs = a.split("\n",-1);
        int out = -1;
        for(int i = 0; i<bs.length; i++){
            if (bs[i].equals(sub)){
                out = i;
                break;
            }
        }
        return out;
    }

    //TODO
    public static String remove(String output, String frameName) throws IOException {
        int index = lineIndex(output,frameName);
        if (index == -1) {
            throw new RuntimeException("Can't remove frame that doesn't exist!");
        } else {
            String out1 = lineSubstring(output,0,index);
            String out2 = lineSubstring(output,index+N+3);
            out2 = lineSubstring(out2,lineIndex(out2,""));
            return out1 + "\n" + out2;
        }
    }

    public static void write(String assetName, String frameName) throws IOException {
        if (assetName.equals("") || frameName.equals("")){
            throw new RuntimeException("Empty name of asset!");
        }
        Path path = path(assetName);
        String output;
        if (Files.exists(path)) {
            output = readFile(assetName);
            int index = lineIndex(output,frameName);
            if (index != -1) {
              output = remove(output,frameName);
            }
        } else {
            output = assetName + "\n100\n\n" + frameName + "\n";
        }
        for (int i = 0; i < N; i++) {
            FreqComponent fc = fcs[i];
            output += fc.getFreq() + " " + fc.getAmp().getRe() + " " + fc.getAmp().getIm() + "\n";
        }
        output += "\nPOINTS\n";
        ArrayList<Pt> pts = FourierPanel.pts;
        for (Pt pt : pts) {
            output += pt.getX() + " " + pt.getY() + "\n";
        }
        output += "\n";

        try {
            // Записывает строку в файл (создает файл или перезаписывает существующий)
            Files.writeString(path, output);
            System.out.println("Saved successfully!");
        } catch (IOException e) {
            System.err.println("Writing error: " + e.getMessage());
        }
    }
    public static String readFile(String assetName) throws IOException {
        return Files.readString(path(assetName)).replace("\r", "");
    }

    public static void read(String assetName, String frameName) throws IOException {
        String a = Files.readString(path(assetName)).replace("\r", "");
        int i = lineIndex(a,frameName);
        String b = lineSubstring(a,i);
        System.out.println(lineSubstring(a,lineIndex(a,"POINTS"),lineIndex(a,"")));
    }

}