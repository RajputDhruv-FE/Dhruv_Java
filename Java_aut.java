import java.awt.*;
import java.awt.event.*;

public class Java_aut extends Frame  implements ActionListener {
    Button b1;
    static int count = 1;

    public Java_aut() {
        setLayout(new FlowLayout());
        b1 = new Button("click me");
      

        add(b1);

        b1.addActionListener(this);
    

        setSize(800, 500);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(count%4 == 1 ){
            setBackground(Color.RED);
            count++;
        }
        else if(count%4 == 2 ){
            setBackground(Color.GREEN);
            count++;
        }
        else if(count%4 == 3 ){
            setBackground(Color.BLUE);
            count++;
        }
        else {
            setBackground(Color.YELLOW);
            count++;
        }
        
    }

    public static void main(String[] args) {
        new Java_aut();
    }


}