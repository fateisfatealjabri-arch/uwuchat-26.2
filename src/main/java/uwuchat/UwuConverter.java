package uwuchat;

import java.util.concurrent.ThreadLocalRandom;

public class UwuConverter {
    private static final String[] ENDINGS = {
        " uwu ♥",
        " owo ☆",
        " >w< ✿",
        " ^w^ ♡",
        " :3 ✧",
        " (⁄ ⁄•⁄ω⁄•⁄ ⁄)",
        " (◕ᴗ◕✿)",
        " (｡♥‿♥｡)",
        " (≧◡≦) ♡",
        " (つ✧ω✧)つ",
        " ~♪",
        " ♥♡♥"
    };

    private static final String[] INLINE_EMOJIS = {
        " ♥", " ♡", " ✿", " ☆", " ✧", " ♪"
    };

    public static String uwuify(String input) {
        if (input == null || input.isEmpty() || input.startsWith("/")) {
            return input;
        }

        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (word.startsWith("http://") || word.startsWith("https://")) {
                result.append(word);
            } else {
                result.append(transformWord(word));

                if (i < words.length - 1 && ThreadLocalRandom.current().nextInt(100) < 15) {
                    result.append(INLINE_EMOJIS[ThreadLocalRandom.current().nextInt(INLINE_EMOJIS.length)]);
                }
            }

            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        if (ThreadLocalRandom.current().nextInt(100) < 65) {
            result.append(ENDINGS[ThreadLocalRandom.current().nextInt(ENDINGS.length)]);
        }

        return result.toString();
    }

    private static String transformWord(String word) {
        String w = word
            .replaceAll("\\bThis\\b", "Dis")
            .replaceAll("\\bthis\\b", "dis")
            .replaceAll("\\bTHIS\\b", "DIS")
            .replaceAll("\\bThat\\b", "Dat")
            .replaceAll("\\bthat\\b", "dat")
            .replaceAll("\\bTHAT\\b", "DAT")
            .replaceAll("\\bThere\\b", "Dere")
            .replaceAll("\\bthere\\b", "dere")
            .replaceAll("\\bTHERE\\b", "DERE")
            .replaceAll("\\bThey\\b", "Dey")
            .replaceAll("\\bthey\\b", "dey")
            .replaceAll("\\bTHEY\\b", "DEY")
            .replaceAll("\\bYou'?re\\b", "Ur")
            .replaceAll("\\byou'?re\\b", "ur")
            .replaceAll("\\bYOU'?RE\\b", "UR")
            .replaceAll("\\bYour\\b", "Ur")
            .replaceAll("\\byour\\b", "ur")
            .replaceAll("\\bYOUR\\b", "UR")
            .replaceAll("\\bYou\\b", "U")
            .replaceAll("\\byou\\b", "u")
            .replaceAll("\\bYOU\\b", "U")
            .replaceAll("\\bWhat\\b", "Wut")
            .replaceAll("\\bwhat\\b", "wut")
            .replaceAll("\\bWHAT\\b", "WUT")
            .replaceAll("(?i)ove", "uv")
            .replaceAll("(?i)the", "da")
            .replaceAll("[rl]", "w")
            .replaceAll("[RL]", "W")
            .replaceAll("n([aeiou])", "ny$1")
            .replaceAll("N([aeiou])", "Ny$1")
            .replaceAll("N([AEIOU])", "NY$1");

        if (w.length() > 3 && Character.isLetter(w.charAt(0)) && ThreadLocalRandom.current().nextInt(100) < 20) {
            char first = w.charAt(0);
            w = first + "-" + w;
        }

        return w;
    }
}
