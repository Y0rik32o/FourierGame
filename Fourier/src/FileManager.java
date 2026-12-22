import javax.swing.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {
    static final int N = 2000;
    static FreqComponent[] fcs;
    static FourierPanel fourierPanel;
    FileManager(FourierPanel fp){
        fourierPanel = fp;
        //fcs = fourierPanel.fourierTransform.invFourier(fourierPanel.fourierTransform.Fourier(MathUtils.interpolate(fourierPanel.pts, Math.max(2000, N))), N);
    }

    public static Path folderPath(AssetFrame asset) {
        return Path.of("Assets/" + asset.assetName);
    }
    public static Path path(AssetFrame asset) {
        return Path.of("Assets/" + asset.assetName + "/" + asset.frameName + ".txt");
    }
    public static boolean notValidPath(AssetFrame asset){
        String forbiddenChars = "/\\:*?\"<>|";

        if (asset.assetName.isEmpty() || asset.frameName.isEmpty()){
            JOptionPane.showMessageDialog(null, "You can't use empty file name!","Error!",JOptionPane.ERROR_MESSAGE);
            return true;
        }
        if (asset.assetName.isBlank() || asset.frameName.isBlank()){
            JOptionPane.showMessageDialog(null, "You can't use blank file name!","Error!",JOptionPane.ERROR_MESSAGE);
            return true;
        }
        for (int i = 0; i < forbiddenChars.length();i++){
            if (asset.assetName.indexOf(forbiddenChars.charAt(i))!=-1 || asset.frameName.indexOf(forbiddenChars.charAt(i))!=-1){
                JOptionPane.showMessageDialog(null, "You can't use \"" +forbiddenChars.charAt(i)+ "\" symbol!","Error!",JOptionPane.ERROR_MESSAGE);
                return true;
            }
        }
        String[] forbiddenStrings = {"CON","PRN","AUX","COM1","COM2","COM3","COM4","COM5","COM6","COM7","COM8","COM9","LPT1","LPT2","LPT3","LPT4","LPT5","LPT6","LPT7","LPT8","LPT9"};
        for (String fs: forbiddenStrings){
            if (asset.assetName.equalsIgnoreCase(fs) || asset.frameName.equalsIgnoreCase(fs)){
                JOptionPane.showMessageDialog(null, "You can't use \"" +fs+ "\" in your file name!","Error!",JOptionPane.ERROR_MESSAGE);
                return true;
            }
        }

        return false;
    }
    public static boolean notValidFolderPath(AssetFrame asset){
        String forbiddenChars = "/\\:*?\"<>|";

        if (asset.assetName.isEmpty()){
            JOptionPane.showMessageDialog(null, "You can't use empty file name!","Error!",JOptionPane.ERROR_MESSAGE);
            return true;
        }
        if (asset.assetName.isBlank()){
            JOptionPane.showMessageDialog(null, "You can't use blank file name!","Error!",JOptionPane.ERROR_MESSAGE);
            return true;
        }
        for (int i = 0; i < forbiddenChars.length();i++){
            if (asset.assetName.indexOf(forbiddenChars.charAt(i))!=-1){
                JOptionPane.showMessageDialog(null, "You can't use \"" +forbiddenChars.charAt(i)+ "\" symbol!","Error!",JOptionPane.ERROR_MESSAGE);
                return true;
            }
        }
        String[] forbiddenStrings = {"CON","PRN","AUX","COM1","COM2","COM3","COM4","COM5","COM6","COM7","COM8","COM9","LPT1","LPT2","LPT3","LPT4","LPT5","LPT6","LPT7","LPT8","LPT9"};
        for (String fs: forbiddenStrings){
            if (asset.assetName.equalsIgnoreCase(fs)){
                JOptionPane.showMessageDialog(null, "You can't use \"" +fs+ "\" in your file name!","Error!",JOptionPane.ERROR_MESSAGE);
                return true;
            }
        }

        return false;
    }

    public static void write(AssetFrame asset) throws IOException {
        fcs = FourierPanel.asset.fcsFreq;
        if (notValidPath(asset)){
            return;
        }

        //fcs = fourierPanel.fourierTransform.invFourier(fourierPanel.fourierTransform.Fourier(MathUtils.interpolate(fourierPanel.pts, Math.max(2000, N))), N);
        Path path = path(asset);
        Path folderPath = folderPath(asset);
        String output;
        if (! Files.exists(folderPath)){
            int option = JOptionPane.showConfirmDialog(null, "Create new asset?");
            if (option == JOptionPane.YES_OPTION) {
                Files.createDirectory(folderPath);
            } else{
                return;
            }
        }
        if (Files.exists(path)) {
            int option = JOptionPane.showConfirmDialog(null, "Rewrite frame?");
            if (option == JOptionPane.YES_OPTION) {
                Files.delete(path);
            } else{
                return;
            }

        }
        output = asset.assetName + "\n"+N+"\n\n" + asset.frameName + "\n";
        for (int i = 0; i < N; i++) {
            FreqComponent fc = fcs[i];
            output += fc.getFreq() + " " + fc.getAmp().getRe() + " " + fc.getAmp().getIm() + "\n";
        }
        output += "\nPOINTS\n";
        ArrayList<Pt> pts = fourierPanel.pts;
        for (Pt pt : pts) {
            output += pt.getX() + " " + pt.getY() + "\n";
        }
        output += "\n";

        try {
            Files.writeString(path, output);
            JOptionPane.showMessageDialog(null,"Saved Successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,"Writing error: " + e.getMessage(),"Error!",JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void read(AssetFrame asset) throws IOException {
        if (notValidPath(asset)){
            JOptionPane.showMessageDialog(null,"File doesn't exist!","Error!",JOptionPane.ERROR_MESSAGE);
            return;
        }
        Path path = path(asset);
        if (Files.notExists(path)){
            JOptionPane.showMessageDialog(null,"File doesn't exist!","Error!",JOptionPane.ERROR_MESSAGE);
            return;
        }


        int option = JOptionPane.showConfirmDialog(null,"Did you saved everything you wanted to before import?");
        if (option == JOptionPane.YES_OPTION) {
            String[] line = Files.readAllLines(path).toArray(String[]::new);

            System.out.println("TEST:");
            line[1].chars().forEach(System.out::println);
            System.out.println("'" + line[1] + "'");
            System.out.println("FIN TEST");
            int N = Integer.parseInt(line[1]);
            int M = Math.min(fourierPanel.harmonicCount,N);
            FourierPanel.asset.setFcsAmp(new FreqComponent[N]);
            for (int i = 0;i<N;i++){
                String[] fcLine = line[i+4].split(" ");
                FourierPanel.asset.setFreqAmp(new FreqComponent(new Complex(Double.parseDouble(fcLine[1]),Double.parseDouble(fcLine[2])),Integer.parseInt(fcLine[0])),i);
            }
            fourierPanel.pts = new ArrayList<>();
            for (int i=N+6;true;i++){
                if (i>=line.length||line[i].isBlank()){
                    break;
                }
                String[] ptLine = line[i].split(" ");
                if (ptLine.length!=2){
                    JOptionPane.showMessageDialog(null,"WTF IS GOING ON!? YOUR POINTS AREN'T POINTING IN 2D!!!","Error!",JOptionPane.ERROR_MESSAGE);
                } else{
                    fourierPanel.pts.add(new Pt(Double.parseDouble(ptLine[0]),Double.parseDouble(ptLine[1])));
                }
            }

            fourierPanel.updateFourierForSaving();
            fourierPanel.repaint();

        }

    }
    public static AssetFrame readToAsset(String assetName, String frameName) throws IOException {
        AssetFrame asset = new AssetFrame(assetName, frameName);
        if (notValidPath(asset)){
            JOptionPane.showMessageDialog(null,"File doesn't exist!","Error!",JOptionPane.ERROR_MESSAGE);
            throw new RuntimeException("File doesn't exist!");
        }
        Path path = path(asset);
        if (Files.notExists(path)){
            JOptionPane.showMessageDialog(null,"File doesn't exist!","Error!",JOptionPane.ERROR_MESSAGE);
            throw new RuntimeException("File doesn't exist!");
        }

        String[] line = Files.readString(path).split("\n",-1);

        int harmonicCount = Math.min(Integer.parseInt(line[1]),AssetFrame.harmonicCount);
        FreqComponent[] harmonics = new FreqComponent[AssetFrame.harmonicCount];
        for (int i = 0;i<harmonicCount;i++){
            String[] fcLine = line[i+4].split(" ");
            if (harmonics[i] != null && ! harmonics[i].amp.equals(new Complex())){
                harmonics[i] = new FreqComponent(new Complex(),i);
            } else {
                harmonics[i] = new FreqComponent(new Complex(Double.parseDouble(fcLine[1]), Double.parseDouble(fcLine[2])), Integer.parseInt(fcLine[0]));
            }
        }
        asset.setFcs(harmonics);
        return asset;
    }
    public static void deleteAsset(AssetFrame asset) throws IOException {
        if (notValidFolderPath(asset)){
            JOptionPane.showMessageDialog(null,"File doesn't exist!","Error!",JOptionPane.ERROR_MESSAGE);
            return;
        }
        Path path = folderPath(asset);
        if (Files.notExists(path)){
            JOptionPane.showMessageDialog(null,"File doesn't exist!","Error!",JOptionPane.ERROR_MESSAGE);
            return;
        }
        int option = JOptionPane.showConfirmDialog(null,"Delete ALL asset?");
        if (option == JOptionPane.YES_OPTION){
            int option1 = JOptionPane.showConfirmDialog(null,"Are you ABSOLUTELY sure!?");
            if (option1 == JOptionPane.YES_OPTION) {
                int option2 = JOptionPane.showConfirmDialog(null,"REALLY!?");
                if (option2 == JOptionPane.YES_OPTION) {
                    Files.delete(path);
                    JOptionPane.showMessageDialog(null,"Okay, fine, I tried to stop you");
                    JOptionPane.showMessageDialog(null,"Deleted successfully");
                }
            }
        }
    }
    public static void delete(AssetFrame asset) throws IOException {
        if (asset.frameName.isBlank()){
            deleteAsset(asset);
            return;
        }
        if (notValidPath(asset)){
            return;
        }
        Path path = path(asset);
        if (Files.notExists(path)){
            JOptionPane.showMessageDialog(null,"File not exists!","Error!",JOptionPane.ERROR_MESSAGE);
            return;
        }
        int option = JOptionPane.showConfirmDialog(null,"Delete frame?");
        if (option == JOptionPane.YES_OPTION){
            Files.delete(path);
        }
    }

}