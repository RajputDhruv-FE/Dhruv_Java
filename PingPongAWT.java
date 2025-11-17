import java.awt.*;
import java.awt.event.*;

public class PingPongAWT extends Frame implements Runnable, KeyListener {

    // Ball position and movement
    int ballX = 100, ballY = 100;
    int ballDX = 5, ballDY = 5;
    int radius = 20;

    // Paddle properties
    int paddleX = 250;
    int paddleY = 350;
    int paddleWidth = 100;
    int paddleHeight = 15;
    int paddleSpeed = 20;

    // Game properties
    boolean gameOver = false;
    int score = 0;

    Thread t;

    public PingPongAWT() {
        setTitle("Ping Pong Game");
        setSize(600, 400);
        setBackground(Color.white);
        setResizable(false);

        addKeyListener(this);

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
            if (!gameOver) {
                // Move the ball
                ballX += ballDX;
                ballY += ballDY;

                // Bounce off left/right walls
                if (ballX <= 0 || ballX >= getWidth() - radius)
                    ballDX = -ballDX;

                // Bounce off top wall
                if (ballY <= 30)
                    ballDY = -ballDY;

                // Check collision with paddle
                if (ballY + radius >= paddleY &&
                    ballX + radius >= paddleX &&
                    ballX <= paddleX + paddleWidth) {

                    ballDY = -ballDY; // bounce up
                    score++;
                }

                // Ball missed paddle — game over
                if (ballY > paddleY + paddleHeight) {
                    gameOver = true;
                }

                repaint();
            }

            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
            }
        }
    }

    public void paint(Graphics g) {
        // Draw border
        g.setColor(Color.gray);
        g.drawRect(20, 40, getWidth() - 40, getHeight() - 60);

        // Draw paddle
        g.setColor(Color.red);
        g.fillRect(paddleX, paddleY, paddleWidth, paddleHeight);

        // Draw ball
        g.setColor(Color.blue);
        g.fillOval(ballX, ballY, radius, radius);

        // Draw score
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Score: " + score, 30, 60);

        if (gameOver) {
            g.setColor(Color.black);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("GAME OVER", 220, 200);
            g.drawString("Final Score: " + score, 220, 240);
        }
    }

    // Paddle movement
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT && paddleX > 0)
            paddleX -= paddleSpeed;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT && paddleX < getWidth() - paddleWidth)
            paddleX += paddleSpeed;

        if (gameOver && e.getKeyCode() == KeyEvent.VK_SPACE) {
            // Reset game
            gameOver = false;
            ballX = 300;
            ballY = 200;
            score = 0;
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new PingPongAWT();
    }
}
