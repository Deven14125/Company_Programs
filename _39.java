
import java.util.Arrays;
import java.util.Scanner;

// Minimum Training Hours to Equalize Skills

// You are given an array representing the skill levels of students.
// Each student has an integer skill value.
// • In one hour of training, a student’s skill level can be increased by 1.
// • Skill levels cannot be decreased.
// • Training can be given to any student for any number of hours.

// Your task is to find the minimum total number of training hours required to make the skill level of any
// two students equal.
public class _39 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "] :");
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        int min = Integer.MAX_VALUE;

        for (int i = 1; i < n; i++) {
            int diff = arr[i] - arr[i - 1];

            min = Math.min(min, diff);
        }

        System.out.print("Minimum Hour Required = " + min);
    }
}
