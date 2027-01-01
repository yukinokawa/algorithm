import java.util.Scanner;

// SWEA 1936. 1대1 가위바위보
// 1: 가위, 2: 바위, 3: 보 (비기는 경우 없음)
class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        // A가 이기는 경우: (가위, 보), (바위, 가위), (보, 바위)
        if ((a == 1 && b == 3) || (a == 2 && b == 1) || (a == 3 && b == 2)) {
            System.out.println("A");
        } else {
            System.out.println("B");
        }
    }
}
