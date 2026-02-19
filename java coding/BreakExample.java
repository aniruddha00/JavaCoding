public class BreakExample {
    public static void main(String[] args) {

        for(int i = 1; i <= 5; i++) {

            if(i == 3) {
                break;  // breaks outer loop
            }

            System.out.println("i: " + i);
        }

        System.out.println("Loop ended.");
    }
}
