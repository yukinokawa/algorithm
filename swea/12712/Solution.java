import java.util.Scanner;

import static java.lang.Math.max;

// SWEA 12712. 파리퇴치3
class Solution
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for(int test_case = 1; test_case <= T; test_case++)
        {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[][] arr = new int[n][n];

            for(int i=0; i<n ; i++) {
                for(int j=0; j<n ; j++) {
                    arr[i][j] = sc.nextInt();
                }
            }

            int sum = 0;

            for(int x=0 ; x<n ; x++) {
                for(int y=0 ; y<n ; y++) {
                    int sum1 = 0;
                    int sum2 = 0;

                    for(int k = 1; k<m ; k++) {
                        if(x+k < n) sum1 += arr[x+k][y];
                        if(y+k < n) sum1 += arr[x][y+k];
                        if(x-k >= 0) sum1 += arr[x-k][y];
                        if(y-k >= 0) sum1 += arr[x][y-k];

                        if(x+k<n && y+k<n) sum2 += arr[x+k][y+k];
                        if(x-k>=0 && y-k>=0) sum2 += arr[x-k][y-k];
                        if(x+k<n && y-k>=0) sum2 += arr[x+k][y-k];
                        if(x-k>=0 && y+k<n) sum2 += arr[x-k][y+k];
                    }

                    int tmp = arr[x][y] + max(sum1, sum2);
                    sum = max(sum, tmp);
                }
            }
            System.out.println("#" + test_case + " " + sum);
        }
    }
}
