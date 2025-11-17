import  java.awt.*;

public  class Practice extends  Frame {
    public Practice(){
        setSize(400,300);
        setVisible(true);
    }
    public void paint(Graphics g){
        g.drawRect(((400-300)/2),((300-100)/2) ,300 ,100 );
        g.drawOval(((400-300)/2),((300-100)/2) ,300 ,100);

    }

    public static void main(String[] args) {
        new Practice();
    }
}