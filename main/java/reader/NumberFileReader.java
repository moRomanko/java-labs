package reader;

import exception.InvalidNumberException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NumberFileReader {

    private static final Logger logger = LogManager.getLogger(NumberFileReader.class);

    private static final BigDecimal MAX_VALUE = BigDecimal.valueOf(Double.MAX_VALUE);

    public List<BigDecimal> read(String fileName)
            throws IOException, InvalidNumberException {

        List<BigDecimal> numbers = new ArrayList<>();

        logger.info("Начато чтение файла: {}", fileName);

        try (BufferedReader reader = Files.newBufferedReader(Path.of(fileName))) {

            String firstLine = reader.readLine();

            if (firstLine == null) {
                throw new InvalidNumberException("Файл пустой");
            }

            int count;

            try {
                count = Integer.parseInt(firstLine.trim());
            } catch (NumberFormatException e) {
                throw new InvalidNumberException("Некорректное количество чисел", e);
            }

            if (count <= 0) {
                throw new InvalidNumberException("Количество чисел должно быть положительным");
            }

            for (int i = 0; i < count; i++) {

                String line = reader.readLine();

                if (line == null || line.isBlank()) {
                    throw new InvalidNumberException("Отсутствует запись номер " + (i + 1));
                }

                String[] data = line.split(";", -1);

                if (data.length != 2) {
                    throw new InvalidNumberException("Некорректный формат записи: " + line);
                }

                String localeCode = data[0].trim();
                String numberValue = data[1].trim();

                Locale locale = getLocale(localeCode);

                BigDecimal number = parseNumber(numberValue, locale);

                numbers.add(number);

                logger.debug("Прочитано число: {}", number);
            }

            if (reader.readLine() != null) {
                throw new InvalidNumberException("В файле больше записей, чем указано");
            }

            logger.info("Успешно прочитано {} чисел", numbers.size());

        } catch (InvalidNumberException e) {

            logger.error("Ошибка входных данных: {}", e.getMessage());
            throw e;

        } catch (IOException e) {

            logger.error("Ошибка чтения файла: {}", fileName, e);
            throw e;

        } catch (OutOfMemoryError e) {

            logger.fatal("Недостаточно памяти для обработки файла", e);
            throw e;
        }

        return numbers;
    }

    private Locale getLocale(String code)
            throws InvalidNumberException {

        return switch (code) {

            case "en-US" -> Locale.US;

            case "ru-RU" -> Locale.forLanguageTag("ru-RU");

            case "de-DE" -> Locale.GERMANY;

            default -> throw new InvalidNumberException("Неизвестная локаль: " + code);
        };
    }

    private BigDecimal parseNumber(String value, Locale locale)
            throws InvalidNumberException {

        if (value.isEmpty()) {
            throw new InvalidNumberException(
                    "Пустое значение числа");
        }

        DecimalFormat format = (DecimalFormat) NumberFormat.getNumberInstance(locale);

        format.setParseBigDecimal(true);
        format.setGroupingUsed(false);

        ParsePosition position = new ParsePosition(0);

        Number parsed = format.parse(value, position);

        if (parsed == null || position.getIndex() != value.length()) {

            throw new InvalidNumberException("Некорректное число: " + value);
        }

        BigDecimal number = (BigDecimal) parsed;

        if (number.abs().compareTo(MAX_VALUE) > 0) {

            throw new InvalidNumberException("Число выходит за допустимый диапазон: " + value);
        }

        return number;
    }
}