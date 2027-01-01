import java.util.Scanner;

// SWEA 1961. 숫자 배열 회전
class Solution
{
    static void rotation(int[][] a, int[][] b, int m) {
        for(int x=0 ; x<m ; x++) {
            for (int y=0 ; y<m ; y++) {
                b[y][m-1-x] = a[x][y];
            }
        }
    }

    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for(int test_case = 1; test_case <= T; test_case++)
        {
            int n = sc.nextInt();
            int[][] arr = new int[n][n];

            for(int x=0 ; x<n ; x++) {
                for(int y=0 ; y<n ; y++){
                    arr[x][y] = sc.nextInt();
                }
            }

            int[][] arr90 = new int[n][n];
            int[][] arr180 = new int[n][n];
            int[][] arr270 = new int[n][n];

            rotation(arr, arr90, n);
            rotation(arr90, arr180, n);
            rotation(arr180, arr270, n);

            System.out.println("#" + test_case);

            for(int x=0 ; x<n ; x++) {
                for(int y=0 ; y<n ; y++){
                    System.out.print(arr90[x][y]);
                }
                System.out.print(" ");

                for(int y=0 ; y<n ; y++){
                    System.out.print(arr180[x][y]);
                }
                System.out.print(" ");

                for(int y=0 ; y<n ; y++){
                    System.out.print(arr270[x][y]);
                }
                System.out.println();
            }
        }
    }
}
