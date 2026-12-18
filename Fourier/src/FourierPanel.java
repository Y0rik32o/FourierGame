import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Path2D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.function.BiConsumer;

public class FourierPanel extends JPanel implements MouseListener, MouseMotionListener{
    public int harmonicCount = 20;
    ArrayList<Pt> pts = new ArrayList<>();
    public static AssetFrame asset = new AssetFrame("assetName","frameName");
    public static BiConsumer<String,String> setName = (assetName, frameName)-> {
        FourierPanel.asset.assetName=assetName;
        FourierPanel.asset.frameName=frameName;
    };
    AffineTransform affineTransform;
    AffineTransform invAffineTransform;
    public  FourierTransform fourierTransform = new FourierTransform();
    long prev = System.currentTimeMillis();
    long now = System.currentTimeMillis();
    long startTime = System.currentTimeMillis();
    int steps = 500;
    Pt dragging = null;
    Path2D curve;
    int hitbox = 6;

    int clip = 1000;
    int bound = 10;
    static UpperPanel.Mode mode = UpperPanel.Mode.FRAME;
    public static Runnable setMode = () -> {
        mode = UpperPanel.mode;
    };
    public static boolean isFirstAnimFrame = false;
    Timer timer = new Timer(16, e -> {
        if (mode == UpperPanel.Mode.ANIMATION){
            updateFourier();
            this.repaint();
        }
    });




    public FourierPanel() throws NoninvertibleTransformException {
        for (int i = 0; i < 10; i++) {
            pts.add(new Pt(70 * Math.cos(2 * Math.PI * i / 10), 70 * Math.sin(2 * Math.PI * i / 10)));
        }
        updateFourier();
        FileManager fileManager = new FileManager(this);
        createAffineTransform();
        this.setMinimumSize(new Dimension(200,200));

        addMouseListener(this);
        addMouseMotionListener(this);
        this.timer.start();
    }

    public void setHarmonicCount(int harmonicCount) {
        this.harmonicCount = Math.clamp(harmonicCount,1,this.steps);
    }
    public void setSteps(int steps){
        this.steps = Math.max(steps,1);
        setHarmonicCount(this.harmonicCount);
        rebuildPath();
    }

    void updateFourier() {
        asset.setFcs(this.fourierTransform.Fourier(MathUtils.interpolate(this.pts, this.steps)));
        rebuildPath();
    }
    void updateFourierForSaving() {
        asset.setFcs(this.fourierTransform.Fourier(MathUtils.interpolate(this.pts,FileManager.N)));
    }

    void createAffineTransform() throws NoninvertibleTransformException {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.translate(this.clip / 2.0 + this.bound, this.clip / 2.0 + this.bound);
        affineTransform.scale(this.clip/200.0,this.clip/200.0);
        this.affineTransform = affineTransform;
        this.invAffineTransform = affineTransform.createInverse();
    }

    void rebuildPath(){
        if (mode == UpperPanel.Mode.FRAME) {
            this.curve = PathBuild.createPath(asset.getFcsAmp(), this.harmonicCount, this.steps);
            if (!this.isFirstAnimFrame){
                this.isFirstAnimFrame = true;
                updateFourier();
                this.repaint();
            };
        } else if (mode == UpperPanel.Mode.ANIMATION) {
            if (this.isFirstAnimFrame){
                this.startTime = System.currentTimeMillis();
                isFirstAnimFrame = false;
                updateFourier();
                this.repaint();
            }
            //TODO??
            AssetFrame a;
            AssetFrame b;
            try {
                a = FileManager.readToAsset("bob", "frameName");
                b = FileManager.readToAsset("bob", "happy");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,"File to rebuild path does not exist!","Error!",JOptionPane.ERROR_MESSAGE);
                return;
            }
            int t = (int) (System.currentTimeMillis() - startTime);
            AssetFrame c = Interpolations.interpolate(a,b,t,500,Interpolations.CUBIC);//TODO
            this.curve = PathBuild.createPath(c.getFcsAmp(), this.harmonicCount, this.steps);
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        super.paintComponent(g2);
        this.clip = Math.min(this.getHeight() - 2 * this.bound, this.getWidth() - 2 * this.bound);
        this.setPreferredSize(new Dimension(this.clip+2*this.bound,this.clip+2*this.bound));
        g2.setColor(Colors.cBg1);
        g2.fillRect(0, 0, this.getWidth(), this.getHeight());
        g2.setColor(Colors.cBg0);
        g2.fillRect(this.bound, this.bound, this.clip, this.clip);

        try {
                createAffineTransform();
            } catch (NoninvertibleTransformException e) {
                throw new RuntimeException(e);
            }
        g2.transform(affineTransform);
        float scale = (float) (1.0 / affineTransform.getScaleX());

        if (FrameUIPanel.lineCheckBox.isSelected()) {
            g2.setColor(Colors.cLine);
            g2.setStroke(new BasicStroke(scale, BasicStroke.CAP_SQUARE, BasicStroke.JOIN_ROUND, 10f * scale, new float[]{15f * scale, 20f * scale, 10f * scale, 10f * scale}, 0f * scale));
            for (int i = 1; i < this.pts.size(); i++) {
                g2.drawLine((int) this.pts.get(i).getX(), (int) this.pts.get(i).getY(), (int) this.pts.get(i - 1).getX(), (int) this.pts.get(i - 1).getY());
            }
            g2.drawLine((int) this.pts.get(this.pts.size() - 1).getX(), (int) this.pts.get(this.pts.size() - 1).getY(), (int) this.pts.get(0).getX(), (int) this.pts.get(0).getY());
        }
        g2.setStroke(new BasicStroke(2.0f*scale, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        if (this.curve==null) {
            rebuildPath();
        }
        if (FrameUIPanel.curveCheckBox.isSelected()) {
            g2.setColor(Colors.cCurve);
            g2.draw(curve);
        }
        g2.transform(this.invAffineTransform);
        if (FrameUIPanel.pointsCheckBox.isSelected()) {
            for (int i = 0; i < this.pts.size(); i++) {
                g2.setColor(Colors.cPoint);
                Pt pt = this.pts.get(i).transform(affineTransform);
                g2.setStroke(new BasicStroke(1.0f, BasicStroke.CAP_SQUARE, BasicStroke.JOIN_ROUND, 10f, new float[]{15f, 20f, 10f, 10f}, 0f));
                g2.fillRect((int) pt.getX() - 4, (int) pt.getY() - 4, 8, 8);
                g2.setColor(Colors.cBg0);
                g2.fillRect((int) pt.getX() - 2, (int) pt.getY() - 2, 4, 4);
            }
        }

        g2.setStroke(new BasicStroke(6.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(Colors.cBg2);
        g2.drawRect(this.bound - 3, this.bound - 3, this.clip + 6, this.clip + 6);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        int mx = e.getX();
        int my = e.getY();

        for (int i = this.pts.size() - 1; i >= 0; i--) {
            Pt pt = pts.get(i);
            Pt ptAtScreen = pt.transform(affineTransform);
            if (Math.abs(ptAtScreen.getX() - mx) <= hitbox && Math.abs(ptAtScreen.getY() - my) <= hitbox) {
                if (e.getButton()==MouseEvent.BUTTON1){
                    this.dragging = pt;
                    break;
                } else if (e.getButton()==MouseEvent.BUTTON3&&pts.size()>=3){
                    pts.remove(i);
                    updateFourier();
                    repaint();
                    dragging = null;
                    return;
                }
            }
        }
        if (this.dragging == null&&e.getButton()==MouseEvent.BUTTON1) {
            Pt m = new Pt(e.getX(), e.getY());
            int size = this.pts.size();
            for (int i = 0; i < size; i++) {
                Pt pt0 = pts.get(i);
                Pt pt1 = pts.get((i + 1) % size);
                Pt pt0AtScreen = pt0.transform(affineTransform);
                Pt pt1AtScreen = pt1.transform(affineTransform);
                if (MathUtils.distanceToSegment(pt0AtScreen, pt1AtScreen, m) <= hitbox) {
                    Pt newPoint = m.transform(invAffineTransform);
                    pts.add(i + 1, newPoint);
                    dragging = pts.get(i + 1);
                    break;
                }
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (this.dragging != null) {
            updateFourier();
            this.dragging = null;
            this.repaint();
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (this.dragging != null) {
            Pt m = new Pt(Math.clamp(e.getX(),this.bound,this.clip+this.bound), Math.clamp(e.getY(),this.bound,this.clip+this.bound)).transform(invAffineTransform);

            dragging.setX(m.getX());
            dragging.setY(m.getY());

            this.now = System.currentTimeMillis();
            int dt = (int) (now - prev);
            if (dt > 50) {
                this.prev = now;
                updateFourier();
            }
            this.repaint();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }


}