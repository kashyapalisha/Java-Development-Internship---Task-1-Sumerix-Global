package partd_arrays_methods;

import java.util.Arrays;

public class ArraySorting {
    public static void main(String[] args) {

        int[] numbers = {50, 20, 40, 10, 30};

        Arrays.sort(numbers);

        System.out.println("Sorted Array:");

        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }
}
