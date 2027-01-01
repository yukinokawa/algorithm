import java.util.Scanner;

// SWEA 2058. 자릿수 더하기
class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        while (n > 0) {
            sum += n % 10; // 일의 자리를 더한다
            n /= 10;       // 일의 자리를 제거한다
        }

        System.out.println(sum);
    }
}
