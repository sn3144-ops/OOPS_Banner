// Class to store a character and its banner pattern
class CharacterPattern {
    private char letter;
    private String[] pattern;   // stores the 7-line banner (or fewer if desired)

    public CharacterPattern(char letter, String[] pattern) {
        this.letter = letter;
        this.pattern = pattern;
    }

    public char getLetter() {
        return letter;
    }

    public String[] getPattern() {
        return pattern;
    }
}

public class UC7 {

    public static void main(String[] args) {

        // Create pattern objects for each character
        CharacterPattern O = new CharacterPattern('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** ",
                "", ""
        });

        CharacterPattern P = new CharacterPattern('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "", ""
        });

        CharacterPattern S = new CharacterPattern('S', new String[]{
                " *** ",
                "*    ",
                " *** ",
                "    *",
                " *** ",
                "", ""
        });

        // Word to print
        String word = "OOPS";

        // Build banner array using data from CharacterPattern objects
        String[] banner = buildBanner(word, O, P, S);

        // Print final banner
        for (String line : banner) {
            System.out.println(line);
        }
    }

    // Builds the banner using stored character patterns
    public static String[] buildBanner(String word, CharacterPattern... patterns) {

        // Determine total lines — using 7-line structure as per UC requirement
        int totalLines = 7 * word.length();
        String[] result = new String[totalLines];
        int index = 0;

        // For every character in the word
        for (char c : word.toCharArray()) {

            // Find matching CharacterPattern instance
            for (CharacterPattern cp : patterns) {
                if (cp.getLetter() == c) {
                    for (String line : cp.getPattern()) {
                        result[index++] = line;
                    }
                }
            }
        }
        return result;
    }
}