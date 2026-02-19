public class ParamConstructorExample {
    int number;
    public ParamConstructorExample(int number) {
        this.number = number;
    }

    public static void main(String[] args) {
        ParamConstructorExample obj = new ParamConstructorExample(100);
        System.out.println("Number:" + obj.number);
    }
}
