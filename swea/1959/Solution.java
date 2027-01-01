import java.util.Scanner;
import static java.lang.Math.max;

// SWEA 1959. 두 개의 숫자열
class Solution
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for ( int t = 0; t<T; t++) {
            int[] a = new int[sc.nextInt()];
            int[] b = new int[sc.nextInt()];
            for (int i = 0; i < a.length; i++) a[i] = sc.nextInt();
            for (int j = 0; j < b.length; j++) b[j] = sc.nextInt();

            int la = a.length;
            int lb = b.length;
            int cnt = Math.abs(la - lb) + 1;
            int max = Integer.MIN_VALUE;

            for (int r = 0; r < cnt; r++) {
                int sum = 0;
                if (la < lb) {
                    for (int x = 0; x < la; x++) {
                        sum += a[x] * b[x + r];
                    }
                } else {
                    for (int y = 0; y < lb; y++) {
                        sum += a[y + r] * b[y];
                    }
                }
                max = max(max, sum);
            }
            System.out.println("#" + (t+1) + " " + max);
        }
    }
}
