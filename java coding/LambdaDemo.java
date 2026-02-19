@FunctionalInterface
interface  Calculator {
    int operator(int a, int b);
}


public class LambdaDemo {
    public static void main(String[] args) {
        //lambda for addition\

        Calculator add = (a,b)-> a + b;
        System.out.println("Addition:" + add.operator(5,3));
        // lambda for multiplication
        Calculator multiply = (a,b)-> a*b;
        System.out.println("Multiplication:" + multiply.operator(5,3));
         // lambda for substraction
        Calculator subtract = (a,b)-> a - b;
        System.out.println("Subtraction:" + subtract.operator(5,3));
    }
}
