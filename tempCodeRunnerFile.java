
// Method Overriding 
// Parent class
class Laptop {
    void laptop() {
        String NameofLaptop = "Dell";
        int Model_No = 111;
        System.out.println("Laptop Name: " + NameofLaptop + ", Model No: " + Model_No);
    }
}

// Child class overriding laptop() method
class Laptop2 extends Laptop {
    void laptop() {
        String NameofLaptop = "HP";
        int Model_No = 112;
        System.out.println("Laptop Name: " + NameofLaptop + ", Model No: " + Model_No);
    }
}

public class practicle15 {
    public static void main(String[] args) {
        Laptop2 obj = new Laptop2(); // Child class object
        obj.laptop(); // Overridden method call
    }
}
