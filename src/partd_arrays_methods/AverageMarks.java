package partd_arrays_methods;

public class AverageMarks {
    public static void main(String[] args) {

        int[] marks = {80, 75, 90, 85, 70};

        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        double average = (double) sum / marks.length;

        System.out.println("Total Marks: " + sum);
        System.out.println("Average Marks: " + average);
    }
}