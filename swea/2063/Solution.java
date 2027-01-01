import java.util.Arrays;
import java.util.Scanner;

// SWEA 2063. 중간값 찾기
class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }

        Arrays.sort(scores);
        System.out.println(scores[n / 2]); // n이 홀수이므로 n/2가 중앙이다
    }
}
