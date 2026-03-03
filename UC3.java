public class UC3 {

    public static void main(String[] args) {

        // Each letter is printed line by line using String.join()

        printO();
        printO();
        printP();
        printS();
    }

    // ----- Letter O -----
    private static void printO() {
        System.out.println(String.join("", " *** "));
        System.out.println(String.join("", "*   *"));
        System.out.println(String.join("", "*   *"));
        System.out.println(String.join("", "*   *"));
        System.out.println(String.join("", " *** "));
        System.out.println(); // empty line between letters
    }

    // ----- Letter P -----
    private static void printP() {
        System.out.println(String.join("", "**** "));
        System.out.println(String.join("", "*   *"));
        System.out.println(String.join("", "**** "));
        System.out.println(String.join("", "*    "));
        System.out.println(String.join("", "*    "));
        System.out.println();
    }

    // ----- Letter S -----
    private static void printS() {
        System.out.println(String.join("", " *** "));
        System.out.println(String.join("", "*    "));
        System.out.println(String.join("", " *** "));
        System.out.println(String.join("", "    *"));
        System.out.println(String.join("", " *** "));
        System.out.println();
    }
}