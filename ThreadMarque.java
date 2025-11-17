
import java.awt.*;

public class ThreadMarque extends Frame implements Runnable {

    Label l1;
    int x = 11, y = 150,flag = 1;

    ThreadMarque() {
        setSize(500, 300);
        setLayout(null);
        setVisible(true);
        l1 = new Label("Thread Running");
        add(l1);
        Thread t1 = new Thread(this);
        t1.start();

    }

    public void run() {
        while (true) {

            
            if(x>500){
                flag = -1;
            }
            if(x<10){
                flag =1;
            }
            x = x +10*flag;
            l1.setBounds(x, y, 50, 20);
            try{
                Thread.sleep(100);
            }
            catch(Exception e){

            }



        }

    }

    public static void main(String[] args) {
        new ThreadMarque();
    }

}
