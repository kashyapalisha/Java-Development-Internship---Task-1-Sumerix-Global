package partd_arrays_methods;

public class SmallestNumber {
    public static void main(String[] args) {

        int[] numbers = {10, 25, 5, 40, 15};

        int smallest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        System.out.println("Smallest Number: " + smallest);
    }
}