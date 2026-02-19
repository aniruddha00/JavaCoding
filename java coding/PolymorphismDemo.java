class Shape {
    void draw(){
        System.out.println("Drwaing a shape.");
    }
}
class Circle extends Shape{
    @Override
    void draw() {
        System.out.println("Drawing a cirle.");
    }
}
class Square extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a cirle.");
    }
}
public class PolymorphismDemo
{
    public static void main(String[] args) {
        Shape s1 = new Circle();
        Shape s2  = new Square();
    }
}
