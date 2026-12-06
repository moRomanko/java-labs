package A19;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TextTransformer {

    private static final Pattern WORD_PATTERN =
            Pattern.compile("[а-яА-Яa-zA-Z]+");

    public String capitalizeWordsWithString(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {

            if (WORD_PATTERN.matcher(word).matches()) {
                word = Character.toUpperCase(word.charAt(0))
                        + word.substring(1);
            }

            result.append(word).append(" ");
        }

        return result.toString().trim();
    }

    public String capitalizeWordsWithStream(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        return Arrays.stream(text.split("\\s+"))
                .map(word -> WORD_PATTERN.matcher(word).matches()
                        ? Character.toUpperCase(word.charAt(0))
                        + word.substring(1)
                        : word)
                .collect(Collectors.joining(" "));
    }
}