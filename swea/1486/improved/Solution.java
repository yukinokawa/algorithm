import java.util.Scanner;

// SWEA 1486. 장훈이의 높은 선반
class Solution {
    static int min;

    static void top(int[] arr, int k, int sum, int b) {
        // B 이상이 되면 더 고를 필요가 없다
        if (sum >= b) {
            min = Math.min(min, sum - b);
            return;
        }
        if (k == arr.length) return;

        top(arr, k + 1, sum, b);          // k번째 점원을 제외
        top(arr, k + 1, sum + arr[k], b); // k번째 점원을 선택
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            int n = sc.nextInt();
            int b = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            min = Integer.MAX_VALUE;
            top(arr, 0, 0, b);
            System.out.println("#" + t + " " + min);
        }
    }
}
