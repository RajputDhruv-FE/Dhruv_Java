
import java.awt.*;

public class OriginalTraficLights extends Frame implements Runnable {

    int redTime = 11;
    int greenTime = 0;
    int yellowTime = 0;
    Thread t;

    public OriginalTraficLights() {
        setSize(300, 500);
        setVisible(true);

        t = new Thread(this);
        t.start();

    }

    public void run() {

        while (true) {
            try {

                Thread.sleep(1000);
            } catch (Exception e) {
            }
            repaint();
            // greenTime--;
            // System.out.println("hiii");

        }

    }

    public void paint(Graphics g) {
        g.setColor(Color.black);
        g.fillRect(10, 10, 100, 300);

        // if (redTime > 0) {
        //     g.setColor(Color.red);
        //     g.fillOval(30, 50, 50, 50);
        //     g.drawString(Integer.toString(--redTime), 30, 250);
        // } else {
        //     if (greenTime == 0) {
        //         greenTime = 5;
        //     }
        //     g.setColor(Color.white);
        //     g.drawOval(30, 50, 50, 50);
        // }
        // if (yellowTime > 0) {
        //     g.setColor(Color.yellow);
        //     g.fillOval(30, 120, 50, 50);
        // } else {
        //     g.setColor(Color.white);
        //     g.drawOval(30, 120, 50, 50);
        // }
        // if (greenTime > 0) {
        //     g.setColor(Color.green);
        //     g.fillOval(30, 190, 50, 50);
        //     g.drawString(Integer.toString(--greenTime), 30, 250);
        // } else {
        //     if(redTime== 0 && greenTime ==0 && yellowTime==0){
        //         yellowTime=4;
        //     }
        //     g.setColor(Color.white);
        //     g.drawOval(30, 190, 50, 50);
        // }
        if (redTime > 0) {

            g.setColor(Color.red);

            g.fillOval(30, 50, 50, 50);
            g.drawString(Integer.toString(--redTime), 30, 250);
            g.setColor(Color.white);

            g.drawOval(30, 120, 50, 50);
            g.drawOval(30, 190, 50, 50);
            if (redTime == 0) {
                greenTime = 5;
            }

        } else if (greenTime > 0) {
            g.setColor(Color.green);

            g.fillOval(30, 190, 50, 50);
            g.drawString(Integer.toString(--greenTime), 30, 250);
            g.setColor(Color.white);

            g.drawOval(30, 120, 50, 50);
            g.drawOval(30, 50, 50, 50);
            if (greenTime == 0) {
                yellowTime = 4;
            }
        } else if (yellowTime > 0) {
            g.setColor(Color.yellow);

            g.fillOval(30, 120, 50, 50);
            g.drawString(Integer.toString(--yellowTime), 30, 250);
            g.setColor(Color.white);

            g.drawOval(30, 50, 50, 50);
            g.drawOval(30, 190, 50, 50);
            if(yellowTime == 0){redTime=11;}
        }

        // g.setColor(Color.white);
        // g.drawOval(30, 50, 50, 50);
        // g.drawOval(30, 120, 50, 50);
        // g.drawOval(30, 190, 50, 50);
    }

    public static void main(String[] args) {
        new OriginalTraficLights();
    }
}
