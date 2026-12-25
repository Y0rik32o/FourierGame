import javax.swing.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {
    static final int N = 500;
    static FreqComponent[] fcs;
    static FourierPanel fourierPanel;
    FileManager(FourierPanel fp){
        fourierPanel = fp;
        fcs = fourierPanel.fourierTransform.invFourier(fourierPanel.fourierTransform.Fourier(MathUtils.interpolate(fourierPanel.pts, Math.max(2000, N))), N);
    }

    public static Path folderPath(String assetName) {
        return Path.of("Assets/" + assetName);
    }
    public static Path path(String assetName, String frameName) {
        return Path.of("Assets/" + assetName + "/" + frameName + ".txt");
    }
    public static boolean notValidPath(String assetName, String frameName){
        String forbiddenChars = "/\\:*?\"<>|";

        if (assetName.isEmpty() || frameName.isEmpty()){
            JOptionPane.showMessageDialog(null, "You can't use empty file name!","Error!",JOptionPane.ERROR_MESSAGE);
            return true;
        }
        if (assetName.isBlank() || frameName.isBlank()){
            JOptionPane.showMessageDialog(null, "You can't use blank file name!","Error!",JOptionPane.ERROR_MESSAGE);
            return true;
        }
        for (int i = 0; i < forbiddenChars.length();i++){
            if (assetName.indexOf(forbiddenChars.charAt(i))!=-1 || frameName.indexOf(forbiddenChars.charAt(i))!=-1){
                JOptionPane.showMessageDialog(null, "You can't use \"" +forbiddenChars.charAt(i)+ "\" symbol!","Error!",JOptionPane.ERROR_MESSAGE);
                return true;
            }
        }
        String[] forbiddenStrings = {"CON","PRN","AUX","COM1","COM2","COM3","COM4","COM5","COM6","COM7","COM8","COM9","LPT1","LPT2","LPT3","LPT4","LPT5","LPT6","LPT7","LPT8","LPT9"};
        for (String fs: forbiddenStrings){
            if (assetName.equalsIgnoreCase(fs) || frameName.equalsIgnoreCase(fs)){
                JOptionPane.showMessageDialog(null, "You can't use \"" +fs+ "\" in your file name!","Error!",JOptionPane.ERROR_MESSAGE);
                return true;
            }
        }

        return false;
    }
    public static boolean notValidPath(String assetName){
        return notValidPath(assetName,"A");
    }

    public static void write(String assetName, String frameName) throws IOException {
        if (notValidPath(assetName, frameName)){
            return;
        }

        fcs = fourierPanel.fourierTransform.invFourier(fourierPanel.fourierTransform.Fourier(MathUtils.interpolate(fourierPanel.pts, Math.max(2000, N))), N);
        Path path = path(assetName,frameName);
        Path folderPath = folderPath(assetName);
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
        output = assetName + "\n"+N+"\n\n" + frameName + "\n";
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

    public static void read(String assetName, String frameName) throws IOException {
        if (notValidPath(assetName, frameName)){
            return;
        }
        Path path = path(assetName, frameName);
        if (Files.notExists(path)){
            JOptionPane.showMessageDialog(null,"File not exists!","Error!",JOptionPane.ERROR_MESSAGE);
            return;
        }


        int option = JOptionPane.showConfirmDialog(null,"Did you saved everything you wanted to before import?");
        if (option == JOptionPane.YES_OPTION) {
            String[] line = Files.readString(path).split("\n",-1);

            int N = Integer.parseInt(line[1]);
            int M = Math.min(fourierPanel.M,N);
            fourierPanel.fcs = new FreqComponent[M];
            for (int i = 0;i<M;i++){
                String[] fcLine = line[i+4].split(" ");
                fourierPanel.fcs[i] = new FreqComponent(new Complex(Double.parseDouble(fcLine[1]),Double.parseDouble(fcLine[2])),Integer.parseInt(fcLine[0]));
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

            fourierPanel.updateFourier();
            fourierPanel.repaint();

        }

    }
    public static void delete(String assetName) throws IOException {
        if (notValidPath(assetName, "A")){
            return;
        }
        Path path = folderPath(assetName);
        if (Files.notExists(path)){
            JOptionPane.showMessageDialog(null,"File not exists!","Error!",JOptionPane.ERROR_MESSAGE);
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
    public static void delete(String assetName,String frameName) throws IOException {
        if (frameName.isBlank()){
            delete(assetName);
            return;
        }
        if (notValidPath(assetName, frameName)){
            return;
        }
        Path path = path(assetName, frameName);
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