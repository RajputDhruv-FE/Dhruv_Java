import java.awt.*;
import java.awt.event.*;

public class TrafficLight extends Frame implements ItemListener{
    Checkbox red, orenge, green;
    CheckboxGroup cbg;
    Color light = Color.BLUE;
    public TrafficLight(){
        setSize(500,300);
        setLayout(new FlowLayout());
        cbg = new CheckboxGroup();
        red = new Checkbox("Red",cbg,false);
        orenge = new Checkbox("orenge",cbg,false);
        green = new Checkbox("green",cbg,false);
        add(red);
        add(orenge);
        add(green);
        red.addItemListener(this);
        orenge.addItemListener(this);
        green.addItemListener(this);
        setVisible(true);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(1);
            }
        });
    }
    public void itemStateChanged(ItemEvent e){
            if(e.getSource() == red){
                light = Color.RED;
                repaint();
            }
            if(e.getSource() == orenge){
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