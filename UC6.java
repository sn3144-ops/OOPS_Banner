public class UC6 {

    public static void main(String[] args) {

        // Build the complete banner by combining method calls
        String[] banner = {
            // First O
            buildO()[0], buildO()[1], buildO()[2], buildO()[3], buildO()[4], "",
            // Second O
            buildO()[0], buildO()[1], buildO()[2], buildO()[3], buildO()[4], "",
            // P
            buildP()[0], buildP()[1], buildP()[2], buildP()[3], buildP()[4], "",
            // S
            buildS()[0], buildS()[1], buildS()[2], buildS()[3], buildS()[4], ""
        };

        // Print the banner using a loop
        for (String line : banner) {
            System.out.println(line);
        }
    }

    // -------------------------
    // Helper Methods for Letters
    // -------------------------

    public static String[] buildO() {
        return new String[]{
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            " *** "
        };
    }

    public static String[] buildP() {
        return new String[]{
            "**** ",
            "*   *",
            "**** ",
            "*    ",
            "*    "
        };
    }

    public static String[] buildS() {
        return new String[]{
            " *** ",
            "*    ",
            " *** ",
            "    *",
            " *** "
        };
    }
}