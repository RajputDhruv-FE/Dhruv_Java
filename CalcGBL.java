import java.awt.*;


public class CalcGBL extends Frame{
    TextField tf1;
    Button n1,n2,n3,n4,n5,n6;
    public CalcGBL(){
        setSize(300,200);
        setVisible(true);
        setLayout(new BorderLayout());
        Panel p1 = new Panel(new BorderLayout());
        GridBagLayout gbl = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        Panel p2 = new Panel();
        p2.setLayout(gbl);
        p2.setBackground(Color.BLUE);


        tf1 = new TextField();
        p1.add(tf1);


        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        n1 = new Button("1");
        p2.add(n1,gbc);
        
         gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        n2 = new Button("2");
        p2.add(n2,gbc);

       gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        n3 = new Button("3");
        p2.add(n3,gbc);

      

         gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        n4 = new Button("4");
        p2.add(n4,gbc);

         gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        n5 = new Button("5");
        p2.add(n5,gbc);

           gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        n6 = new Button("6");
        p2.add(n6,gbc);

        add(p1,BorderLayout.NORTH);
        add(p2,BorderLayout.CENTER);

    }

    public static void main(String[] args) {
        new CalcGBL();
    }
}