// Interface A
interface A {
    void showA();
}

// Interface B
interface B {
    void showB();
}

// Class C implements both interfaces
class C implements A, B {

    // Implementing method of interface A
    public void showA() {
        System.out.println("Interface A");
    }

    // Implementing method of interface B
    public void showB() {
        System.out.println("Interface B");
    }
}

// Main class
public class TestInterface {
    public static void main(String[] args) {

        C obj = new C();
        obj.showA();
        obj.showB();
    }
}
