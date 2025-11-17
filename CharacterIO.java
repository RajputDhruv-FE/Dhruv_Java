
import java.io.FileWriter;
import java.io.IOException;

public class CharacterIO{
    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("create.txt");
        fw.write('h');
        fw.write('r');
        fw.close();
    }
}