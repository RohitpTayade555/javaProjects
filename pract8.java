public class pract8 {
    public static void main(String[] args) {//stat inverted
        int row, col;

        for (row = 1; row <= 5; row++) {
            for (col = 5; col >= row; col--) { // here is row are always same but columan is decresing from 5 to 1
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
