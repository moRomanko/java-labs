// Дан предикат condition и две функции ifTrue и ifFalse.
// Написать метод ternaryOperator, который из них построит новую функцию,
// возвращающую значение функции ifTrue, если предикат выполнен, и значение ifFalse иначе.
// 1 - , 2 -

package t19;

public interface MyFunction<T, R> {

    R apply(T value);
}
