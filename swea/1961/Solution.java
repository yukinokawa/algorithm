import java.util.Scanner;

// SWEA 1961. 숫자 배열 회전
class Solution {
    // a를 시계 방향으로 90도 회전한 결과를 b에 저장
    static void rotation(int[][] a, int[][] b, int n) {
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < n; y++) {
                b[y][n - 1 - x] = a[x][y];
            }
        }
    }

    // 배열의 한 행을 공백 없이 이어 붙이기
    static void appendRow(StringBuilder sb, int[] row) {
        for (int v : row) {
            sb.append(v);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            int n = sc.nextInt();
            int[][] arr = new int[n][n];
            for (int x = 0; x < n; x++) {
                for (int y = 0; y < n; y++) {
                    arr[x][y] = sc.nextInt();
                }
            }

            int[][] arr90 = new int[n][n];
            int[][] arr180 = new int[n][n];
            int[][] arr270 = new int[n][n];
            rotation(arr, arr90, n);
            rotation(arr90, arr180, n);
            rotation(arr180, arr270, n);

            sb.append("#").append(t).append("\n");
            for (int x = 0; x < n; x++) {
                appendRow(sb, arr90[x]);
                sb.append(" ");
                appendRow(sb, arr180[x]);
                sb.append(" ");
                appendRow(sb, arr270[x]);
                sb.append("\n");
            }
        }
        System.out.print(sb);
    }
}
