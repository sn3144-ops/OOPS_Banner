/**
 * Class representing a banner character and its multi-line pattern.
 */
class BannerCharacter {
    private final char letter;
    private final String[] pattern;

    public BannerCharacter(char letter, String[] pattern) {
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

import java.util.*;

public class UC8 {

    public static void main(String[] args) {

        // ------------------------------
        // 1. Create Map of Patterns
        // ------------------------------
        Map<Character, BannerCharacter> patternMap = new HashMap<>();

        patternMap.put('O', new BannerCharacter('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        }));

        patternMap.put('P', new BannerCharacter('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        }));

        patternMap.put('S', new BannerCharacter('S', new String[]{
                " *** ",
                "*    ",
                " *** ",
                "    *",
                " *** "
        }));

        // ------------------------------
        // 2. Word to Render
        // ------------------------------
        String word = "OOPS";

        // ------------------------------
        // 3. Render the banner
        // ------------------------------
        renderBanner(word, patternMap);
    }

    // ----------------------------------------------------
    // Render banner row-by-row (correct banner formatting)
    // ----------------------------------------------------
    public static void renderBanner(String word, Map<Character, BannerCharacter> map) {

        // All characters use 5 visible rows (as in UC2)
        int rows = 5;

        for (int r = 0; r < rows; r++) {
            StringBuilder line = new StringBuilder();

            for (char c : word.toCharArray()) {
                BannerCharacter bc = map.get(c);
                if (bc != null) {
                    line.append(bc.getPattern()[r]).append("  "); // space between letters
                }
            }

            System.out.println(line);
        }
    }
}