import  java.awt.*;

public  class PaperQBorder extends Frame{
    Button b1,b2,b3;
    public PaperQBorder(){
        setSize(500,300);

        BorderLayout bl = new BorderLayout();
        Panel p1 = new Panel();
        Panel p2 = new Panel();
        Panel p3 = new Panel();
        

        b1 = new Button("B1");
        b2 = new Button("B2");
        p1.setLayout(new FlowLayout());
        p1.setBackground(Color.YELLOW);
        p1.add(b1);
        p1.add(b2);

        p2.setLayout(new GridLayout(2, 1));
        p2.setBackground(Color.CYAN);
        p2.add(new Label("L1"));
        p2.add(new Label("L2"));

        b3  = new Button("B3");
        p3.setLayout(new GridLayout(2,1));
        p3.add(new TextField());
        p3.add(b3);


     




        

        setLayout(bl);
        add(p1,BorderLayout.NORTH);
        add(p2,BorderLayout.WEST);
        add(p3,BorderLayout.CENTER);
        


        setVisible(true);
    }
    public static void main(String[] args) {
        new PaperQBorder();
    }
}