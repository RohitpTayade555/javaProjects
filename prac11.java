public class prac11 { //concept of constructorr

    int rollNo;
    String name;

    // Default Constructor without parameters
    prac11() {

        rollNo = 44;
        name = "Rohit \"(Defult_Constructor )\"";
    }

    // Parameterized Constructor
    prac11(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name + " (Parameterized Constructor)");
    }

    public static void main(String[] args) {
        prac11 s1 = new prac11(); // calls default constructor
        prac11 s2 = new prac11(38, "Aatharva"); // calls parameterized constructor
        s1.display();
        s2.display();
    }
}
