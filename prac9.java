public class prac9 { // paramitrized methode
    void multi(int x, int z) {
        int mul;
        mul = x * z;
        System.out.println("sum is that :  " + mul);
    }

    public static void main(String[] args) {

        prac9 sum = new prac9();
        sum.multi(2, 3);

    }
}
