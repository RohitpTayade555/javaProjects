public class prac13 {// multilevl inheritence 

    class A {
        void showA() {
            System.out.println("This is Class A");
        }
    }

    class B extends A {
        void showB() {
            System.out.println("This is Class B");
        }
    }

    class C extends B {
        void showC() {
            System.out.println("This is Class C");
        }
    }

    public static void main(String[] args) {

        prac13 outer = new prac13();

        // Creating object of inner class C
        C obj = outer.new C();

        obj.showA();
        obj.showB();
        obj.showC();
    }
}
