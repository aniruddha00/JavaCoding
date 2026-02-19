public class FinalParameterExample {
    void display(final int num){
        System.out.println("the number is:" + num);
        // num = 20; // compilation error cannot assign a value to final parameter
    }
}

public static void main(String[] args) {
    FinalParameterExample obj = new FinalParameterExample();
    obj.display(10); // passes the parameter
}
