import java.awt.*;
import java.awt.event.*;
public class TraficLightpr8 extends Frame implements ActionListener{
   
    Color light = Color.RED;
    MenuItem red,green,yellow;
    public TraficLightpr8(){
        setSize(500,300);
        setLayout(null);

        MenuBar mb = new MenuBar();

        Menu colors= new Menu("Colors");

         red = new MenuItem("Red");
         yellow = new MenuItem("Yellow");
         green = new MenuItem("Green");

        colors.add(red);
        colors.add(yellow);
        colors.add(green);

        mb.add(colors);

        red.addActionListener(this);
        yellow.addActionListener(this);
        green.addActionListener(this);

        
        setVisible(true);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(1);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
             if(e.getSource() == red){
                light = Color.RED;
                repaint();
            }
            if(e.getSource() == yellow){
                light = Color.ORANGE;
                repaint();
            }
            if(e.getSource() == green){
                light = Color.GREEN;
                repaint();
            }
    }
    
    public void paint(Graphics g){
        if(light == Color.RED){
             g.setColor(light);
        g.fillOval(100, 100, 100, 100);
        }
        else{
             g.drawOval(100, 100, 100, 100);
        }
         if(light == Color.ORANGE){
             g.setColor(light);
        g.fillOval(200, 100, 100, 100);
        
        }
        else{
             g.drawOval(200, 100, 100, 100);
        }
         if(light == Color.GREEN){
             g.setColor(light);
        g.fillOval(300, 100, 100, 100);
        }
        else{
             g.drawOval(300, 100, 100, 100);
        }
        // g.setColor(light);
        // g.fillOval(100, 100, 100, 100);
    }
    public static void main(String[] args) {
        new TrafficLight();
    }
}