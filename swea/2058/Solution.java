import java.util.Scanner;
import java.io.FileInputStream;

// SWEA 2058. 자릿수 더하기
// 105처럼 중간에 0이 있는 수에서 틀리는 처음 코드 (고친 코드: improved/Solution.java)
class Solution
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        int sum = 0;

        for (int i=0 ; i<4 ; i++) {
            sum += T%10;
            T = T / 10;
            if(T%10 == 0) break;
        }

        System.out.println(sum);
    }
}
