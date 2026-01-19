public class prac16 {
    public static void main(String[] args) {
        int  arry[] = { 1, 2, 3, 4, 5 };

        try {
            System.out.println(arry[19]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: You are trying to access an index that does not exist!");
            System.out.println("but the code is Sucesfuly compiled");

        }
    }

}
