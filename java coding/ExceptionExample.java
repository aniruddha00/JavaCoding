import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionExample {
    public static void main(String[] args) {
        try {
            File file = new File("nonexistent.txt");
            FileReader fr = new FileReader(file);
        int result = 10/0;
            System.out.println("Result ." + result);
    } catch (IOException e ) {
            System.out.println("Caught checked exception:" + e);
        } catch (ArithmeticException e) {
            System.out.println("Caught unchecked exception. ");
        } finally {
            System.out.println("Finally block executed.");
        }
        }
}
