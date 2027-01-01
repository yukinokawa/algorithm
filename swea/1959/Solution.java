import java.util.Scanner;

// SWEA 1959. 두 개의 숫자열
class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            int[] a = new int[sc.nextInt()];
            int[] b = new int[sc.nextInt()];
            for (int i = 0; i < a.length; i++) a[i] = sc.nextInt();
            for (int j = 0; j < b.length; j++) b[j] = sc.nextInt();

            // a가 항상 짧은 쪽이 되도록 교환
            if (a.length > b.length) {
                int[] tmp = a;
                a = b;
                b = tmp;
            }

            int best = Integer.MIN_VALUE; // 모든 합이 음수일 수 있다
            for (int r = 0; r <= b.length - a.length; r++) {
                int sum = 0;
                for (int x = 0; x < a.length; x++) {
                    sum += a[x] * b[x + r];
                }
                best = Math.max(best, sum);
            }
            System.out.println("#" + t + " " + best);
        }
    }
}
