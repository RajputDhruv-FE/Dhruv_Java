import java.awt.*;
import java.awt.event.*;

public class ThreadBanner extends Frame implements Runnable , ActionListener {
    Label l1;
    int x = 0, y = 150;

    TextField messageField,sizeField;
    Button startButton;
    Choice directionChoice,coloField;

    ThreadBanner() {
        setSize(500, 300);
        setLayout(null);
        setVisible(true);
       coloField = new Choice();
         coloField.setBounds(50, 50, 80, 30);
        coloField.add("RED");
        coloField.add("GREEN");
        coloField.add("BLUE");
        add(coloField);
        messageField = new TextField(10);
        messageField.setBounds(50, 100, 100, 30);
        add(messageField);
        sizeField = new TextField(10);
        sizeField.setBounds(50, 150, 100, 30);
        add(sizeField);
        directionChoice = new Choice();
        directionChoice.setBounds(50, 200, 100, 30);
        directionChoice.add("Left");
        directionChoice.add("Right");
        add(directionChoice);
        startButton = new Button("Start");
        startButton.setBounds(200, 50, 80, 30);
        add(startButton);
        startButton.addActionListener(this);


    }

    public void run() {
        while (true) {
            if(directionChoice.getSelectedItem().equals("Left")){
                while (true) {
                    if (x <= 0) {
                        x=500;
                        break;
                    }
                    l1.setBounds(x -= 10, y, 50, 20);
                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {
                    }
                }
            }
            else{
                while (true) {
                    if (x >= 500) {
                        x=0;
                        break;
                    }
                    l1.setBounds(x += 10, y, 50, 20);
                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {
                    }
                }
            }

        }

    }
    public void actionPerformed(ActionEvent e) {
        
        l1 = new Label(messageField.getText());
        l1.setFont(new Font("Arial", Font.PLAIN, Integer.parseInt(sizeField.getText())));
        // l1.setForeground(Color.decode(coloField.getText()));
        if(coloField.getSelectedItem().equals("RED")){
            l1.setForeground(Color.RED);
        }
        else if(coloField.getSelectedItem().equals("GREEN")){
            l1.setForeground(Color.GREEN);
        }
        else{
            l1.setForeground(Color.BLUE);
        }
        add(l1);
        Thread t1 = new Thread(this);
        t1.start();
        if(directionChoice.getSelectedItem().equals("Left")){
            x=500;
        }
        else{
            x=0;
        }
    }

    public static void main(String[] args) {
        new ThreadBanner();
    }

}