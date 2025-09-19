package assigment2;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1 = 0 ,n2= 1 , n3;
		System.out.print("Fibonacci series" );
		for (int i = 2; ; i++) {
				n3=n1+n2;
				if (n3 > 13);
				break;
				
				System.out.print(" " + n3);
				n1=n2;
				n2=n3;
				
		}
	}

}