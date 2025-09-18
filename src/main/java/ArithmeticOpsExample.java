public class ArithmeticOpsExample {
	public static void main(String[] args) {
		int number1 = 10;
		int number2 = 20;
		
		char operator = '*';
		
		switch(operator) {
			case '+':
				System.out.println(number1 + number2);
				break;
			case '-':
				System.out.println(number1 - number2);
				break;
			case '*':
				System.out.println(number1 * number2);
				break;
			case '/':
				System.out.println(number1 / number2);
				break;
			default:
				System.out.println("Only standard arithmetic operations allowed!!!");
		}
	}
}
