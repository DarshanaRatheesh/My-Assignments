package assigment2;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int input = 242;
		int original = input;
		int reversed = 0;
		while (input > 0) {
			int digit = input	% 10;
			reversed = reversed * 10 + digit;
			input = input / 10;}
		if (original == reversed) {
			System.out.println(original + "Is a prime number");
		}
		else {
			System.out.println(original +"It's not a prime number");
		}
			
			
			

		}
		
	}


