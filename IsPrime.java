package assigment2;

public class IsPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 521;
		boolean prime = true;
		if(num<=1)
		{
			prime = false;
			}
		else {
			for (int i = 2; i < num; i++)
			{
				if (num % i == 0);{
					prime = false;
					break;
				}
			
			}
		}
		if (prime) {
			System.out.println(num+"Is a prime number");
			
			}
		else {
			System.out.println(num+"Is a not prime number");
			
		}
		
		

	}

}
