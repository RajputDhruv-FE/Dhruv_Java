import java.awt.*;
import java.awt.event.*;

public class canvaspr7 extends Frame implements ItemListener{
    CheckboxGroup sg;
    Checkbox r,o,l,rr;
    Mycanvas c;
    String shape = "";
    public canvaspr7(){

        super("canvas example");
        setSize(500,300);
        c = new Mycanvas();
        c.setBackground(Color.RED);

        sg = new CheckboxGroup();
        r = new Checkbox("rect",sg,false);
        o = new Checkbox("oval",sg,false);
        l = new Checkbox("line",sg,false);
        rr = new Checkbox("rounded",sg,false);

        Panel p1 = new Panel();
        p1.add(r);
        p1.add(o);
        p1.add(l);
        p1.add(rr);

        add(p1,BorderLayout.NORTH);
        add(c,BorderLayout.CENTER);

        r.addItemListener(this);
        o.addItemListener(this);
        l.addItemListener(this);
        rr.addItemListener(this);




        setVisible(true);

    }

    public void itemStateChanged(ItemEvent r){
        shape = sg.getSelectedCheckbox().getLabel();
        c.repaint();
    }

    class Mycanvas extends Canvas{
            int x= 100,y=100,d=80;
        public void paint(Graphics g){
            g.setColor(Color.BLACK);
            if(shape.equals("rect")){
                g.drawRect(x, y, 100, 50);
            }
            else if(shape.equals("oval")){
                g.drawOval(x, y, d, d);
            }else if(shape.equals("line")){
                g.drawLine(x, y, x+50, y+50 );
            }else if(shape.equals("rounded")){
                g.drawRoundRect(x, y, 100, 50,10,10);
            }
        }
    }

    public static void main(String[] args) {
            new canvaspr7();
    }
}
