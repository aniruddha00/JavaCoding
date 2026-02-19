class Parent{
    final void display(){
        System.out.println("this is a final method");
    }
}

class Child extends Parent {

}



public class FinalMethodExample {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
