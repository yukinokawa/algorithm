import java.util.Scanner;

// SWEA 1486. 장훈이의 높은 선반
class Solution {
    public static int min;

    public static void top(int[] arr, int k, int sum, int b) {
        if (arr.length == k) {
            if (sum - b >= 0) {
                min = Math.min(min, sum - b);
            }
            return;
        }

        top(arr, k + 1, sum, b);
        top(arr, k + 1, sum + arr[k], b);
    }

    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int test_case = 1; test_case <= T; test_case++) {
            int n = sc.nextInt();
            int b = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            min = Integer.MAX_VALUE;
            top(arr, 0, 0, b);
            System.out.println("#" + test_case + " " + min);
        }
    }
}
