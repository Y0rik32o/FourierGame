import javax.swing.*;
import java.awt.*;

public class MyPanel extends JPanel { // наследуемся от базовой панели
    Asset hero;
    public MyPanel(Asset hero) {
        this.hero=hero;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.hero.draw(g);

    }
}