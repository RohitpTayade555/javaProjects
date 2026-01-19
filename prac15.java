// Method Overriding
class Laptop {
    void laptop() {
        String NameofLaptop = "Dell";
        int Model_No = 111;
        System.out.println("Parent Class -> Laptop Name: " + NameofLaptop + ", Model No: " + Model_No);
    }
}

// Child class overriding parent's method
class GamingLaptop extends Laptop {
    void laptop() {
        String NameofLaptop = "HP";
        int Model_No = 112;
        System.out.println("Child Class -> Laptop Name: " + NameofLaptop + ", Model No: " + Model_No);
    }
}

public class prac15 {
    public static void main(String[] args) {
        Laptop obj = new GamingLaptop();  // Upcasting
        obj.laptop(); // Calls overridden method
    }
}
