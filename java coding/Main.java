public class PublicExample {
    public void display(){
        System.out.println("this is a public method ");
    }
}

public class Main{
    public static void main(String[] args) {
        PublicExample obj = new PublicExample();
        obj.display();
    }
}