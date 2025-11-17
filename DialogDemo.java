import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class DialogDemo extends Frame implements ActionListener{
    Button b1;
    TextField tf;
    Dialog d1;
    public DialogDemo(){
        setSize(500,300);
        setLayout(new FlowLayout());
        b1 = new Button("verify age");
        tf = new TextField(10);
        add(tf);
        add(b1);
        b1.addActionListener(this);
        setVisible(true);
        addWindowListener( new WindowAdapter(){
            public void windowClosing(WindowEvent we){
                System.exit(1);
            }
        });

    }
    public void actionPerformed(ActionEvent e){
        String age =tf.getText();
        int age_int = Integer.parseInt(age);
        d1 = new Dialog(this,"warning",true);
            d1.setSize(300,200);
            d1.setLayout(new FlowLayout());
            d1.addWindowListener(new WindowAdapter(){
                public void windowClosing(WindowEvent we){
                    d1.dispose();
                }
            });
        if(age_int < 18){ 
            d1.add(new Label("you are not eligible to vote"));
            d1.setVisible(true);
        }
        else{
            d1.add(new Label("you are eligible to vote"));
            d1.setVisible(true);
        }

    }
    public static void main(String[] args) {
        new DialogDemo();
    }
}