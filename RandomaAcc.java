import java.io.*;

public class RandomaAcc{
    public static void main(String[] args) {
        try{
            RandomAccessFile raf = new RandomAccessFile("random.txt","rw");
            raf.writeInt(100);
            raf.writeDouble(29.95);
            raf.writeUTF("Hello Random Access File");

            raf.seek(0); // Move to the beginning
            int intValue = raf.readInt();
            double doubleValue = raf.readDouble();
            String stringValue = raf.readUTF();

            System.out.println("Integer: " + intValue);
            System.out.println("Double: " + doubleValue);
            System.out.println("String: " + stringValue);

            raf.close();
        }catch(Exception e){
            System.out.println(e);      

        }
    }
}