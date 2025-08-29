import java.util.*;
class code {
	public static void main(String[]args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		int num2 = row;
		for(int i=1; i<=row; i++) {

			for(int sp=1; sp<i;sp++) {
				System.out.print("\t");
			}

		int num = num2;
		for(int j=1; j<=row-i+1; j++) {
			System.out.print(num+"\t");
		}

		System.out.println("");
		num2--;
		}
	}
}
