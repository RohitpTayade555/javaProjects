//num is divisible by 3 and 5 or not or by both 3 and 5

public class prac5 {
    public static void main(String[] args) {
      
        int num1 = 3 , num2 = 5 ;
        System.out.println("the Program about , given  numbers 3 & 5  are disible or not ");
        

        if (num1%3 ==0 && num2%5==0 ) {
            System.out.println(" the given number  is completly Devisible by 3 and 5 And the numbs are " +num1 + "," +num2 );
        }
        else if(num1%3 ==0  ){ 
            System.out.println(num1+" This number is Divsible by 3 only  not by 5 ");
        }
         else if(num2%5 ==0  ){
            System.out.println(num2+" This number is Divsible by 5 only  not by 3");
        }
        else{
            System.out.println(" this rusult is not found and nor divisible  by 3 or 5 ");
        }

    }
}
