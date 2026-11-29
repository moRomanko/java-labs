// 9. Вывести коллекцию количества вхождений символа в тексте соответственно из файла.
// 1 - SymbolCounter, 2 - BiFunction

package t9;

@FunctionalInterface
public interface SymbolCounter {

    long count(String text, char symbol);
}