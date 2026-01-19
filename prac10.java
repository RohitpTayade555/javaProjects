//methode of overloading 

public class prac10 {

    static class Maths {

        void calcu() {
            int x = 2, t = 4;
            int sum = x * t;
            System.out.println("the reqired sum is " + sum);
        }

        void calcu(int a, int b) {

            int sumation = a * b;
            System.out.println("sumation is " + sumation);
        }

    }

    public static void main(String args[]) {
        Maths call = new Maths();
        call.calcu();

    }

}
