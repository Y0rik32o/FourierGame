import javax.swing.*;
import java.awt.*;

public class MyPanel extends JPanel { // наследуемся от базовой панели
    Cat cat;
    public MyPanel(Cat cat) {
        this.cat = cat;
    }

    // В этой функции панель рисует себя на чистом холсте g
    // эта функция вызывается много раз и часто
    // каждый раз мы рисуем все с чистого листа (на чистом холсте g)
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //System.out.println("TEST");
        //g.drawRect(20, 10, 200, 100);
        long time = System.currentTimeMillis();
        double s1 = (2*Math.sin(time/300.0) + 3.0)*200.0;
        double s2 = (Math.cos(time/300.0));
        cat.setX((int) s1); // двигаем одного из котиков
        cat.setScale(s2);
        g.setColor(Color.CYAN);
        g.fillRect(-10,-10,4000,4000);
        g.setColor(Color.GREEN);
        g.fillRect(-10,500,4000,3000);
        cat.paint((Graphics2D) g);

    }
}