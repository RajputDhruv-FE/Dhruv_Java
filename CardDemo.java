import java.awt.*;
import java.awt.event.*;

public class CardDemo extends Frame implements ActionListener{
    Button b1,b2;
    public CardDemo(){
        setSize(500,300);
        setTitle("CardDemo");
        setVisible(true);
        CardLayout cl = new CardLayout();
        setLayout(cl);
        Panel p1 = new Panel();
        Panel p2 = new Panel();
        b1 = new Button("Next");
        b2 = new Button("Prev");
        p1.setLayout(new FlowLayout());
        p2.setLayout(new FlowLayout());
        p1.add(b1);
        p1.add(new Label("This is Panel 1"));
        p2.add(b2);

        add(p1,"1");
        add(p2,"2");

        cl.show(this,"1");


      b1.addActionListener(this);
      b2.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e){
        CardLayout cl = (CardLayout)getLayout();
        if(e.getSource() == b1){
            cl.show(this, "2");
        }
        if(e.getSource() == b2){
            cl.show(this, "1");
        }
    }
    public static void main(String[] args) {
        new CardDemo();
    }
}