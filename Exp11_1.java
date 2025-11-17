
import java.io.*;
public class Exp11_1{
    public static void main(String[] args) throws IOException {
        if(args.length<1){
            System.out.println("Please provide a file name as a command-line argument.");
            return;
        }
        FileInputStream f1 = new FileInputStream(args[0]);
        int spaceCount=0,newLineCount=1,charCount=0;
        int d;
        while((d=f1.read())!= -1){
            
            if((char)d==' '){
                spaceCount++;
            }
            if((char)d=='\n'){
                newLineCount++;
            }
            charCount++;
        }
        System.out.println("Number of words: "+(spaceCount+1));
        System.out.println("Number of lines: "+newLineCount);
        System.out.println("Number of characters: "+charCount);
        

    }
}