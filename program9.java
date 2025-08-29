import java.util.*;
class code {
	public static void main(String[]args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		for(int i=1; i<=row; i++) {

			for(int sp=1; sp<i;sp++) {
				System.out.print("\t");
			}

		int num = row+64;
		for(int j=1; j<=row-i+1; j++) {
			System.out.print((char)num--+"\t");
		}

		System.out.println("");
		}
	}
}
