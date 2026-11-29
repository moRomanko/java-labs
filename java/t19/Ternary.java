package t19;
import java.util.function.Function;
import java.util.function.Predicate;

public class Ternary {

    private static <T, R> R ternaryOperator(T value, Predicate<T> condition, Function<T, R> ifTrue, Function<T, R> ifFalse) {

        return condition.test(value) ? ifTrue.apply(value) : ifFalse.apply(value);
    }

    public static MyFunction<Integer, String>
    customFunction() {

        return value -> ternaryOperator(value,
                        x -> x >= 0,
                        x -> "Positive",
                        x -> "Negative");
    }

    public static Function<Integer, String>
    builtInFunction() {

        return value -> ternaryOperator(value,
                        x -> x >= 0,
                        x -> "Positive",
                        x -> "Negative");
    }
}