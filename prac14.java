// Abstract class
abstract class Shape {
    // Abstract method (no body)
    abstract void draw();
    // Normal method
    void show() {
        System.out.println("This is a shape.");
    }
}
// Child class
class Circle extends Shape {

    // Implementing the abstract method
    void draw() {
        System.out.println("Drawing a Circle.");
    }
}
public class prac14 {

    public static void main(String[] args) {

        // Cannot create object of abstract class
        // Shape s = new Shape();  // 

        Shape s = new Circle();   // ✔ Allowed (Upcasting)
        s.show();                 // Normal method from abstract class
        s.draw();                 // Implementation of abstract method
    }
}
