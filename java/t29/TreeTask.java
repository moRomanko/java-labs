package t29;

import java.util.function.ToIntFunction;

public class TreeTask {

    private static int calculateDepth(
            int[] numbers) {

        BinarySearchTree tree = new BinarySearchTree();

        for (int number : numbers) {
            tree.insert(number);
        }

        return tree.depth();
    }

    public static TreeDepthCalculator
    customCalculator() {

        return numbers -> calculateDepth(numbers);
    }

    public static ToIntFunction<int[]>
    builtInCalculator() {

        return numbers -> calculateDepth(numbers);
    }
}