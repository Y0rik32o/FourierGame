import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.IOException;
import java.util.Hashtable;

public class FrameUIPanel extends JPanel{
    JTextField assetNameField = new JTextField("assetName",20);
    JTextField frameNameField = new JTextField("frameName",20);
    JSlider mSlider = new JSlider(JSlider.VERTICAL,0,120,1);
    JSlider stepsSlider = new JSlider(JSlider.VERTICAL,500,2000,500);
    JButton importButton = new JButton("Import from file");
    JButton exportButton = new JButton("Export to file");
    JButton removeButton = new JButton("Delete frame/asset");
    public static JCheckBox pointsCheckBox = new JCheckBox("Dots",true);
    public static JCheckBox lineCheckBox = new JCheckBox("Line",true);
    public static JCheckBox curveCheckBox = new JCheckBox("Curve",true);

    FourierPanel panel;

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Color cBg1 = Colors.cBg1;
        g.setColor(cBg1);
        g.fillRect(0,0,this.getWidth(),this.getHeight());

    }

    public FrameUIPanel(FourierPanel panel){
        this.panel=panel;
        setLayout(new GridBagLayout());
        Integer[] values = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48, 50, 52, 54, 56, 58, 60, 62, 64, 66, 68, 70, 72, 74, 76, 78, 80, 82, 84, 86, 88, 90, 92, 94, 96, 98, 100, 105, 110, 115, 120, 125, 130, 135, 140, 145, 150, 155, 160, 165, 170, 175, 180, 185, 190, 195, 200, 205, 210, 215, 220, 225, 230, 235, 240, 245, 250, 255, 260, 265, 270, 275, 280, 285, 290, 295, 300, 310, 320, 330, 340, 350, 360, 370, 380, 390, 400, 410, 420, 430, 440, 450, 460, 470, 480, 490, 500};
        Hashtable<Integer,Integer> valueTable = new Hashtable<>();
        Hashtable<Integer,JLabel> labelTable = new Hashtable<>();
        for(int i =0;i<=120;i++){
            valueTable.put(i,values[i]);
            if (i%5 == 0) {
                labelTable.put(i, new JLabel(values[i].toString()));
            } else {
                labelTable.put(i, new JLabel(""));
            }
        }

        this.mSlider.setPaintTicks(true);
        this.mSlider.setLabelTable(labelTable);
        this.mSlider.setMajorTickSpacing(5);
        this.mSlider.setMinorTickSpacing(1);
        this.mSlider.setPaintLabels(true);
        this.mSlider.setOpaque(false);
        this.mSlider.addChangeListener(e -> {
            int M = valueTable.get(this.mSlider.getValue());
            this.panel.setHarmonicCount(M);
            this.panel.updateFourier();
            this.panel.repaint();
        });

        this.stepsSlider.setPaintTicks(true);
        this.stepsSlider.setMajorTickSpacing(100);
        this.stepsSlider.setMinorTickSpacing(50);
        this.stepsSlider.setPaintLabels(true);
        this.stepsSlider.setOpaque(false);
        this.stepsSlider.addChangeListener(e -> {
            int steps = this.stepsSlider.getValue();
            this.panel.setSteps(steps);
            this.panel.updateFourier();
            this.panel.repaint();
        });
        this.exportButton.addActionListener(e -> {
            try {
                FileManager.write(FourierPanel.asset);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        this.importButton.addActionListener(e -> {
            try {
                FileManager.read(FourierPanel.asset);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        this.removeButton.addActionListener(e -> {
            try{
                FileManager.delete(FourierPanel.asset);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        pointsCheckBox.addActionListener(e ->{
            this.panel.repaint();
        });
        lineCheckBox.addActionListener(e ->{
            this.panel.repaint();
        });
        curveCheckBox.addActionListener(e ->{
            this.panel.repaint();
        });
        assetNameField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                FourierPanel.setName.accept(assetNameField.getText(),frameNameField.getText());
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                FourierPanel.setName.accept(assetNameField.getText(),frameNameField.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                FourierPanel.setName.accept(assetNameField.getText(),frameNameField.getText());
            }
        });
        frameNameField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                FourierPanel.setName.accept(assetNameField.getText(),frameNameField.getText());
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                FourierPanel.setName.accept(assetNameField.getText(),frameNameField.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                FourierPanel.setName.accept(assetNameField.getText(),frameNameField.getText());
            }
        });

        GridBagConstraints gbc = new GridBagConstraints(0,0,6,1,1.0,0.0,GridBagConstraints.EAST,GridBagConstraints.HORIZONTAL,new Insets(10, 10, 10, 10),0,0);
        this.add(this.assetNameField,gbc);
        gbc = new GridBagConstraints(0,1,3,1,1.0,0.0,GridBagConstraints.EAST,GridBagConstraints.HORIZONTAL,new Insets(10, 10, 10, 10),0,0);
        this.add(this.frameNameField,gbc);
        gbc = new GridBagConstraints(0,2,1,1,1.0,0.0,GridBagConstraints.WEST,GridBagConstraints.HORIZONTAL,new Insets(10, 10, 10, 10),0,0);
        this.add(this.exportButton,gbc);
        gbc = new GridBagConstraints(1,2,1,1,1.0,0.0,GridBagConstraints.WEST,GridBagConstraints.HORIZONTAL,new Insets(10, 10, 10, 10),0,0);
        this.add(this.importButton,gbc);
        gbc = new GridBagConstraints(2,2,1,1,1.0,0.0,GridBagConstraints.WEST,GridBagConstraints.HORIZONTAL,new Insets(10, 10, 10, 10),0,0);
        this.add(this.removeButton,gbc);
        gbc = new GridBagConstraints(0,3,1,1,1.0,0.0,GridBagConstraints.CENTER,GridBagConstraints.HORIZONTAL,new Insets(10, 10, 10, 10),0,0);
        this.add(pointsCheckBox,gbc);
        gbc = new GridBagConstraints(1,3,1,1,1.0,0.0,GridBagConstraints.CENTER,GridBagConstraints.HORIZONTAL,new Insets(10, 10, 10, 10),0,0);
        this.add(lineCheckBox,gbc);
        gbc = new GridBagConstraints(2,3,1,1,1.0,0.0,GridBagConstraints.CENTER,GridBagConstraints.HORIZONTAL,new Insets(10, 10, 10, 10),0,0);
        this.add(curveCheckBox,gbc);
        gbc = new GridBagConstraints(0,4,1,1,0.0,1.0,GridBagConstraints.CENTER,GridBagConstraints.BOTH,new Insets(10, 10, 10, 10),0,0);
        this.add(this.mSlider,gbc);
        gbc = new GridBagConstraints(1,4,1,1,0.0,1.0,GridBagConstraints.CENTER,GridBagConstraints.BOTH,new Insets(10, 10, 10, 10),0,0);
        this.add(this.stepsSlider,gbc);
    }
}
