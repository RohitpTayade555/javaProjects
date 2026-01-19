 class prac12 { //constructor overloadingg
    int a, b, sum;

    prac12(int x, int y) {
        a = x;
        b = y;
        System.out.println("its The  A " + a + " its the B " + b+ "From Paramitrized cons");
    }

    prac12() {

        System.out.println("this is from the Unparamitrized constructor  ");
    }

    public static void main(String[] args) {
        prac12 show = new prac12();
          prac12 obj2 = new prac12(3, 5);

    }

}
