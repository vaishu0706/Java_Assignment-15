import java.util.*;
class code {
	public static void main(String[]args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		char ch = 'A';
		int num1 = 65;
		for(int i=row; i>=1; i--) {

			for(int sp=row; sp>i;sp--) {
				System.out.print("\t");
			}

		int num = ch;
		int num2 = num1;
		for(int j=1; j<=i+1-1; j++) {

			if((i+j)%2==0) {
			 	System.out.print((char)num+"\t");
				num++;
				num2++;

			} else {
			
				System.out.print(num2+++"\t");
				num++;
			}
		}

		System.out.println("");
		ch++;
		num1++;
		}
	}
}
