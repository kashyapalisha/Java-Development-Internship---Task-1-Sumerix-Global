package partd_arrays_methods;

public class LinearSearch {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};
        int search = 30;

        boolean found = false;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == search) {
                System.out.println("Number found at position: " + (i + 1));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Number not found.");
        }
    }
}
