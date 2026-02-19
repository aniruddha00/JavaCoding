abstract class Animal {
    abstract void sound();

    void sleep(){
        System.out.println("Animal is sleeping...");
    }
}

class Dog extends Animal{
    @Override
    void sleep() {
        System.out.println("Dog barks: Woof Woof!");
    }
}







public class AbstractClass {
    public static void main(String[] args) {
        Animal myDog = new Dog();  //polymorphism
        myDog.sound();  // calls Dog's implementation
        myDog.sleep();  // calls concrete method from abstract clas
    }
}
