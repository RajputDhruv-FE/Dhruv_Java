import java.awt.*;
import java.awt.event.*;

public class MenuExp extends Frame implements ActionListener{
    MenuItem i1,i2,i3,i4,i5;
    String text = " ";
    public MenuExp() {
        setSize(800,500);
        setVisible(true);
        setLayout(null);
        MenuBar mb = new  MenuBar();
        setMenuBar(mb);
        Menu file = new Menu("File");
        mb.add(file);
        i1= new MenuItem("New");
        i2= new MenuItem("Save");
        i3= new MenuItem("Exit");
        file.add(i1);
        file.add(i2);
        file.add(i3);
        Menu edit = new Menu("Edit");
        mb.add(edit);
        i4= new MenuItem("copy");
        i5= new MenuItem("paste");

        edit.add(i4);
        edit.add(i5);

        i1.addActionListener(this);
        i3.addActionListener(this);
        i2.addActionListener(this);
        i4.addActionListener(this);
        i5.addActionListener(this);
        
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == i1){
            text = "New file created";
            repaint();
        }
        if(e.getSource() == i2){
            text = "saved";
            repaint();
        }if(e.getSource() == i3){
            text = "exit";
            repaint();
        }
        if(e.getSource() == i4){
            text = "copy";
            repaint();
        }
        if(e.getSource() == i5){
            text = "paste";
            repaint();
        }
    }
    public void paint(Graphics g){
        g.drawString(text, 200, 100);
    }
    public static void main(String[] args) {
        new MenuExp();
    }
}