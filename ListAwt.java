import java.awt.*;
import java.awt.event.*;

public class ListAwt extends Frame implements ItemListener{

    public ListAwt(){
        setSize(500,300);
        setLayout(null);
        Choice l1 = new Choice();
        l1.add("RED");
        l1.add("BLUE");
        l1.add("YELLOW");
        l1.setBounds(100,100,100,100);
        add(l1);
        l1.addItemListener(this);
        setVisible(true);
        addWindowListener(new WindowAdapter( ){
              public void windowClosing(WindowEvent we){
                System.exit(1);
            }
        }
          
         );
    }
    public void itemStateChanged(ItemEvent e){
        Choice l = (Choice)e.getSource();
        String item = l.getSelectedItem();
        if(item == "RED"){
            setBackground(Color.RED);
        }
        if(item.equals("BLUE")){
            setBackground(Color.BLUE);
        }
        if(item.equals("YELLOW")){
            setBackground(Color.YELLOW);
            System.out.println("YELLOW");
        }
        
    }
    
    public static void main(String[] args) {
        new ListAwt();
        
    }
}