package moveballpanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class MoveBallPanel extends JPanel {
    private static final int RADIUS = 20; 
    private static final int TARGET_RADIUS = 5; 
    private static final int STEP = 5;    

    private int ballX, ballY;             
    private int targetX, targetY;         
    private boolean clicked = false;      
    private final Timer timer;

    public MoveBallPanel() {
        setPreferredSize(new Dimension(600, 400));
        setBackground(Color.WHITE);

        timer = new Timer(15, e -> moveBall());

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!clicked) {
                
                    ballX = getWidth() / 2;
                    ballY = getHeight() / 2;
                    clicked = true;
                }
               
                targetX = e.getX();
                targetY = e.getY();
                timer.start();
                repaint(); 
            }
        });
    }

    private void moveBall() {
     
        ballX += Math.max(-STEP, Math.min(STEP, targetX - ballX));
        ballY += Math.max(-STEP, Math.min(STEP, targetY - ballY));

        if (ballX == targetX && ballY == targetY) {
            timer.stop();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!clicked) {
            ballX = getWidth() / 2;
            ballY = getHeight() / 2;
        }

       
        if (clicked && (ballX != targetX || ballY != targetY)) {
            g.setColor(Color.BLACK);
            g.fillOval(targetX - TARGET_RADIUS, targetY - TARGET_RADIUS,
                    2 * TARGET_RADIUS, 2 * TARGET_RADIUS);
        }

        g.setColor(Color.BLUE);
        g.fillOval(ballX - RADIUS, ballY - RADIUS, 2 * RADIUS, 2 * RADIUS);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Move a Ball to the Clicked Point");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MoveBallPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
