import java.awt.*;
import java.awt.event.*;
public class Java_awt_task extends Frame implements ActionListener{
    Button b1;
    TextField tf1;
    TextArea ta1;

    public Java_awt_task() {
        setLayout(new BorderLayout());
        b1 = new Button("Submit");
        tf1 = new TextField(20);
        ta1 = new TextArea(5, 40);

        ta1.setEditable(false); // Make the text area read-only
        tf1.setText("Enter your message here...");

        GridLayout gridLayout = new GridLayout(1, 2);
        Panel inputPanel = new Panel(gridLayout);
        inputPanel.add(tf1);
        inputPanel.add(b1);
        inputPanel.setSize(500,200);


        
        add(ta1, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);

        b1.addActionListener(this);
        tf1.addActionListener(this); // Allow pressing Enter to submit

        setSize(800, 500);
        setVisible(true);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent we){
                System.exit(1);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        String msg = tf1.getText();
        ta1.append(msg+ "\n");
        tf1.setText(""); // Clear the text field after submission

    }




    public static void main(String[] args){
        new Java_awt_task();

    }

}