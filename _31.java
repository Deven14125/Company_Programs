// LEGO Tower (Alternate Color Stack)
// Program Definition:

// You are given two arrays red[] and blue[]. Each index represents one LEGO block position, where red[i] is
// the height of a red block and blue[i] is the height of a blue block at the same position.
// Your task is to find the maximum height of a tower that can be built by stacking blocks using the
// following rules:
// 1. You can start the tower with either red or blue block.
// 2. The colors of the blocks must alternate (red → blue → red → … or blue → red → blue → …).
// 3. From each index, only one block can be used (either red[i] or blue[i]), and each block can be
// used only once.
// Input: red = [3, 5, 2]
//  blue = [4, 1, 6]
// Output: 14
// Explanation
// • Start with blue (4), then red (5), then blue (6).
// • otal height = 4 + 5 + 6 = 14
// Input: red = [2, 7, 4, 1]
//  blue = [3, 5, 6, 2]
// Output: 18
// Explanation
// • Start with red and alternate colors:
// • Red (3)
// • Blue (7)
// • Red (6)
// • Blue (1)
// • Total height = 3 + 7 + 6 + 1 = 17
import java.util.Scanner;

public class _31 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array : ");
        int n = sc.nextInt();

        int[] red = new int[n];
        int[] blue = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter red[" + i + "] : ");
            red[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Enter blue[" + i + "] : ");
            blue[i] = sc.nextInt();
        }

        int startRed = 0;
        int startBlue = 0;

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0) {
                startRed += red[i];
                startBlue += blue[i];
            } else {
                startRed += blue[i];
                startBlue += red[i];
            }
        }

        int result = Math.max(startRed, startBlue);

        System.out.println("Max Height = " + result);
    }
}
