import java.util.Scanner;

public class _14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a val of n :");
		int n = sc.nextInt();
		
		int[] price = new int[n];
		
		for(int i = 0;i<n;i++){
			System.out.print("Enter a["+i+"] :");
			price[i] = sc.nextInt();
		}
		
		int maxProfit = 0;
		for(int i = 1;i<n;i++){
			if(price[i] > price[i-1]){
				maxProfit += price[i] - price[i-1];
			}
		}
		
		System.out.println("Max Profit = "+maxProfit);
	}
}
