import java.io.IOException;

public class ThrowsExample {
    public static void main(String[] args) {
        try {
            readFile();

        } catch (IOException e){
            System.out.println("An IOException occurred:" + e.getMessage());
        }
    }
    public static void readFile() throws IOException {
        throw new IOException("File not Found");
    }
}
