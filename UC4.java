public class OOPSBannerUC4 {

    public static void main(String[] args) {

        // Build banner lines in a String array
        String[] banner = {
            // Letter O
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            " *** ",
            "",

            // Letter O
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            " *** ",
            "",

            // Letter P
            "**** ",
            "*   *",
            "**** ",
            "*    ",
            "*    ",
            "",

            // Letter S
            " *** ",
            "*    ",
            " *** ",
            "    *",
            " *** ",
            ""
        };

        // Loop through the array and print each line
        for (String line : banner) {
            System.out.println(line);
        }
    }
}