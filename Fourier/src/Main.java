import javax.swing.*;
import java.awt.*;
import java.awt.geom.NoninvertibleTransformException;

public class Main {
    public static void main(String[] args) throws NoninvertibleTransformException {
        Toolkit.getDefaultToolkit().setDynamicLayout(false);
        JFrame frame = new JFrame();
        frame.setLayout(null);
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        FourierPanel fPanel = new FourierPanel();
        UIPanel uiPanel = new UIPanel(fPanel);
        frame.add(fPanel);
        frame.add(uiPanel);

        frame.setResizable(true);


        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
        final int h = frame.getHeight()-39;
        final int w = frame.getWidth()-16;
        fPanel.setBounds(0,0,h,h);
        uiPanel.setBounds(h,0,w-h,h);
    }
}