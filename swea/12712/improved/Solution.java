import java.util.Scanner;

import static java.lang.Math.max;

// SWEA 12712. 파리퇴치3
class Solution {
    // 0~3: + 방향, 4~7: x 방향
    static final int[] DX = {1, -1, 0, 0, 1, 1, -1, -1};
    static final int[] DY = {0, 0, 1, -1, 1, -1, 1, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[][] arr = new int[n][n];

            for (int x = 0; x < n; x++) {
                for (int y = 0; y < n; y++) {
                    arr[x][y] = sc.nextInt();
                }
            }

            int answer = 0;

            for (int x = 0; x < n; x++) {
                for (int y = 0; y < n; y++) {
                    int plus = arr[x][y];
                    int cross = arr[x][y];

                    for (int d = 0; d < 8; d++) {
                        for (int k = 1; k < m; k++) {
                            int nx = x + DX[d] * k;
                            int ny = y + DY[d] * k;

                            // 영역을 벗어나면 이 방향의 탐색을 끝낸다
                            if (nx < 0 || nx >= n || ny < 0 || ny >= n) break;

                            if (d < 4) plus += arr[nx][ny];
                            else cross += arr[nx][ny];
                        }
                    }

                    answer = max(answer, max(plus, cross));
                }
            }

            System.out.println("#" + t + " " + answer);
        }
    }
}
