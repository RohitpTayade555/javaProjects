
// student passed or failed
public class prac4 {
   
    public static void main(String args[]) {
        int num = 88;
        System.out.println(" program for marks to check you're pass or fail : ");
       

        if (num >= 85) {
            System.out.println("He/She is Passed With First Class ");
        } else if (num >= 65 || num == 60) {
            System.out.println("He/She is Passed  ");
        } else if (num >= 50 || num >= 35) {
            System.out.println("He/She is just Passed at Boundry ");
        } else {
            System.out.println("You are failed , try you luck next time  ");
        }

    }

}
