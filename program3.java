import java.util.*;
class code {
	public static void main(String[]args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Row:");
		int row = sc.nextInt();

		int num = 64+row;
		for(int i=1; i<=row; i++) {

			for(int sp=1; sp<=(row-i);sp++) {
				System.out.print("\t");
			}

			
		int val = num;
		for(int j=1; j<=i; j++) {

			System.out.print((char)val+++"\t");
		}
		System.out.println("");
		num--;
		}
	}
}
