import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;


public class UpperPanel extends JPanel{
    public enum Mode{FRAME,ANIMATION}
    public static Mode mode = Mode.FRAME;
    JButton frameButton = new JButton("Frame redactor");
    JButton animationButton = new JButton("Animation");
    JButton closeButton = new JButton("x");
    JFrame frame;



    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Color cBg2 = Colors.cBg2;
        g.setColor(cBg2);
        g.fillRect(0,0,this.getWidth(),this.getHeight());
    }
    public UpperPanel(JFrame frame){
        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        this.frameButton.setPreferredSize(new Dimension(200,this.getHeight()));
        this.animationButton.setPreferredSize(new Dimension(200,this.getHeight()));
        this.closeButton.setPreferredSize(new Dimension(60,this.getHeight()));
        this.frame = frame;

        this.closeButton.addActionListener(e ->{
           int answer = JOptionPane.showConfirmDialog(null,"Exit?");
           if (answer == JOptionPane.YES_OPTION){
               this.frame.dispatchEvent(new WindowEvent(this.frame,WindowEvent.WINDOW_CLOSING));
           }
        });
        this.frameButton.addActionListener(e ->{
            mode = Mode.FRAME;
            UIPanel.setMode.run();
            FourierPanel.setMode.run();
        });
        this.animationButton.addActionListener(e ->{
            mode = Mode.ANIMATION;
            UIPanel.setMode.run();
            FourierPanel.setMode.run();
        });

        this.add(Box.createHorizontalStrut(10));
        this.add(frameButton);
        this.add(Box.createHorizontalStrut(20));
        this.add(animationButton);
        this.add(Box.createHorizontalGlue());
        this.add(closeButton);
        this.add(Box.createHorizontalStrut(10));
    }
}
