import javax.swing.*;
import java.awt.*;

public class UIPanel extends JPanel{
    FourierPanel panel;
    AnimationUIPanel aui;
    FrameUIPanel fui;

    public static Runnable setMode;


    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Color cBg1 = Colors.cBg1;
        g.setColor(cBg1);
        g.fillRect(0,0,this.getWidth(),this.getHeight());
    }

    public UIPanel(FourierPanel panel){
        this.panel=panel;
        this.aui = new AnimationUIPanel(panel);
        this.fui = new FrameUIPanel(panel);
        CardLayout layout = new CardLayout();
        setLayout(layout);
        this.add(fui, UpperPanel.Mode.FRAME.name());
        this.add(aui, UpperPanel.Mode.ANIMATION.name());
        setMode = () -> {
            layout.show(this, UpperPanel.mode.name());
        };
    }
}

