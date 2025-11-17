import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class MovingBallsAWT extends Frame implements Runnable {

    int BALL_COUNT = 4;
    int[] x = new int[BALL_COUNT];
    int[] y = new int[BALL_COUNT];

    // direction flags
    boolean[] moveRight = new boolean[BALL_COUNT];
    boolean[] moveDown = new boolean[BALL_COUNT];

    int radius = 30;
    Random rand = new Random();
    Thread t;

    public MovingBallsAWT() {
        setTitle("Moving Balls ");
        setSize(600, 400);
        setBackground(Color.white);

        // initialize positions and directions
        for (int i = 0; i < BALL_COUNT; i++) {
            x[i] = rand.nextInt(getWidth() - radius);
            y[i] = rand.nextInt(getHeight() - radius);
            moveRight[i] = rand.nextBoolean();
            moveDown[i] = rand.nextBoolean();
        }

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);

        t = new Thread(this);
        t.start();
    }

    public void run() {
        while (true) {
            for (int i = 0; i < BALL_COUNT; i++) {

                // horizontal movement
                if (moveRight[i]) {
                    x[i] += 5;
                    if (x[i] >= getWidth() - radius) {
                        moveRight[i] = false; // bounce back
                    }
                } else {
                    x[i] -= 5;
                    if (x[i] <= 0) {
                        moveRight[i] = true; // bounce forward
                    }
                }

                // vertical movement
                if (moveDown[i]) {
                    y[i] += 5;
                    if (y[i] >= getHeight() - radius) {
                        moveDown[i] = false; // bounce up
                    }
                } else {
                    y[i] -= 5;
                    if (y[i] <= 0) {
                        moveDown[i] = true; // bounce down
                    }
                }
            }

            repaint();
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
            }
        }
    }

    public void paint(Graphics g) {
        g.setColor(Color.blue);
        for (int i = 0; i < BALL_COUNT; i++) {
            g.fillOval(x[i], y[i], radius, radius);
        }
    }

    public static void main(String[] args) {
        new MovingBallsAWT();
    }
}
