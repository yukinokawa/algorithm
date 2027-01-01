import java.util.Scanner;
import java.io.FileInputStream;
import java.util.Arrays;

// SWEA 2063. 중간값 찾기
class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
        int[] m = new int[n];
        
        for (int i = 0 ; i <n ; i++ ) {
        	m[i] = sc.nextInt();
        }
        
        Arrays.sort(m);
        System.out.println(m[n/2]);	
	}
}
