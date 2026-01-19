public class pract7 { //star upright 
    public static void main(String[] args) {
        int rows, cols;

        // Nested for looping
        for (rows = 1; rows <= 5; rows++) {// give frst priority to row then columan
            for (cols = 1; cols <= rows; cols++) {
                System.out.print("*");

            }
            System.out.println();
        }

    }

}
