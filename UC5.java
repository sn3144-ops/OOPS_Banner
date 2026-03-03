public class UC5 {

    public static void main(String[] args) {

        // Inline array declaration + initialization with String.join()
        String[] banner = {
            // Letter O
            String.join("", " *** "),
            String.join("", "*   *"),
            String.join("", "*   *"),
            String.join("", "*   *"),
            String.join("", " *** "),
            "",

            // Letter O
            String.join("", " *** "),
            String.join("", "*   *"),
            String.join("", "*   *"),
            String.join("", "*   *"),
            String.join("", " *** "),
            "",

            // Letter P
            String.join("", "**** "),
            String.join("", "*   *"),
            String.join("", "**** "),
            String.join("", "*    "),
            String.join("", "*    "),
            "",

            // Letter S
            String.join("", " *** "),
            String.join("", "*    "),
            String.join("", " *** "),
            String.join("", "    *"),
            String.join("", " *** "),
            ""
        };

        // Loop to print each line
        for (String line : banner) {
            System.out.println(line);
        }
    }
}