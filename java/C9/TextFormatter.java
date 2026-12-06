package C9;

import java.util.Arrays;

public class TextFormatter {

    public String formatWithString(String text, int maxLineLength) {

        if (text == null || text.isBlank()) {
            return "";
        }

        String normalizedText = text
                .trim()
                .replaceAll("\\s+", " ");

        String[] words = normalizedText.split(" ");

        StringBuilder result = new StringBuilder();
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {

            if (currentLine.isEmpty()) {
                currentLine.append(word);
            } else if (currentLine.length() + 1 + word.length()
                    <= maxLineLength) {

                currentLine.append(" ").append(word);
            } else {
                result.append(currentLine).append("\n");
                currentLine.setLength(0);
                currentLine.append(word);
            }
        }

        result.append(currentLine);

        return result.toString();
    }

    public String formatWithStream(String text, int maxLineLength) {

        if (text == null || text.isBlank()) {
            return "";
        }

        String[] words = text
                .trim()
                .replaceAll("\\s+", " ")
                .split(" ");

        StringBuilder result = Arrays.stream(words)
                .collect(
                        StringBuilder::new,
                        (sb, word) -> {

                            int lastLineStart =
                                    sb.lastIndexOf("\n");

                            int currentLineLength =
                                    lastLineStart == -1
                                            ? sb.length()
                                            : sb.length()
                                            - lastLineStart
                                            - "\n".length();

                            if (currentLineLength == 0) {
                                sb.append(word);
                            } else if (currentLineLength + 1 + word.length()
                                    <= maxLineLength) {

                                sb.append(" ").append(word);
                            } else {
                                sb.append("\n")
                                        .append(word);
                            }
                        },
                        StringBuilder::append
                );

        return result.toString();
    }
}