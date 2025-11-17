import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public  class ListExp extends  Frame implements ActionListener{
    public ListExp(){
        setSize(300,200);
        setVisible(true);
        List l1 = new List(1);
        l1.add("Save");
        l1.add("Open");
        l1.add("Close");
        add(l1);
        l1.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e){
        List l = (List) e.getSource();
        System.err.println(l.getSelectedItem());
    }

    public static void main(String[] args) {
        new ListExp();
    }
}