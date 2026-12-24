import java.util.Arrays;

public class PartA {
    static double calculateBill(int units) {
        if (units <= 100) {
            return 0.0;
        } else if (units <= 200) {
            return (units - 100) * 2.25;
        } else if (units <= 400) {
            return 100 * 2.25 + (units - 200) * 4.50;
        } else {
            return 100 * 2.25 + 200 * 4.50 + (units - 400) * 6.00;
        }
    }

    public static void main(String[] args) {
        int[] readings = {80, 150, 350, 500, -20};

        for (int i = 0; i < readings.length; i++) {
            int units = readings[i];

            if (units < 0) {
                System.out.println(units + " units -> Invalid reading");
            } else {
                System.out.println(" " + units + " units -> Rs " + calculateBill(units));
            }
        }

        //A2 code
        int[] marks = {72, 45, 91, 60, 88, 35, 77};

        int highest = marks[0];
        int lowest = marks[0];
        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > highest) {
                highest = marks[i];
            }
            if (marks[i] < lowest) {
                lowest = marks[i];
            }
            sum += marks[i];
        }

        double average = (double) sum / marks.length;

        int aboveAverage = 0;
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > average) {
                aboveAverage++;
            }
        }

        int highestMark = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > highestMark) {
                secondHighest = highestMark;
                highestMark = marks[i];
            } else if (marks[i] < highestMark && marks[i] > secondHighest) {
                secondHighest = marks[i];
            }
        }

        for (int left = 0, right = marks.length - 1; left < right; left++, right--) {
            int temp = marks[left];
            marks[left] = marks[right];
            marks[right] = temp;
        }

        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Above average: " + aboveAverage);
        System.out.println("Second highest: " + secondHighest);
        System.out.println("Reversed: " + Arrays.toString(marks));
    }
}