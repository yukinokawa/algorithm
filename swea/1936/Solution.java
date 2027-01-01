import java.util.Scanner;
import java.io.FileInputStream;

// SWEA 1936. 1대1 가위바위보
class Solution
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        int T;
        T=sc.nextInt();

        String res = "";

        if(T==1) {
            T=sc.nextInt();
            if(T==2) res = "B";
            else res = "A";
        }
        else if (T==2) {
            T=sc.nextInt();
            if(T==1) res = "A";
            else res = "B";
        }
        else {
            T=sc.nextInt();
            if(T==1) res = "B";
            else res = "A";
        }

        System.out.println(res);
    }
}
