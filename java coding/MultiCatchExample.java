public class MultiCatchExample {
    public static void main(String[] args) {
        try {
            int[] numbers = {1,2,3};
            System.out.println(numbers[5]);
            String text = null;
            System.out.println(text.length());
        } catch (ArrayIndexOutOfBoundsException | NullPointerException ex ){
            System.out.println("Exception occurred:" + ex.getMessage());
        }
    }
}
