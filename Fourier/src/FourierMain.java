

import javax.swing.*;
import java.awt.*;
import java.awt.geom.NoninvertibleTransformException;

public class FourierMain {
    public static void main(String[] args) throws NoninvertibleTransformException {
        Toolkit.getDefaultToolkit().setDynamicLayout(false);
        JFrame frame = new JFrame();
        frame.setLayout(null);
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        FourierPanel fPanel = new FourierPanel();
        UIPanel uiPanel = new UIPanel(fPanel);
        UpperPanel upperPanel = new UpperPanel(frame);
        frame.add(fPanel);
        frame.add(uiPanel);
        frame.add(upperPanel);

        frame.setResizable(true);
        frame.setUndecorated(true);


        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
        final int h1 = 40;
        final int h = frame.getHeight();
        final int w = frame.getWidth();
        upperPanel.setBounds(0,0,w,h1);
        fPanel.setBounds(MathUtils.rect(0,h1,h-h1,h));
        uiPanel.setBounds(MathUtils.rect(h-h1,h1,w,h));
    }
}