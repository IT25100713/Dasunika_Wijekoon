public class Calculator{
	public static void main(String[]args){
		
		
		// Expression 1: (3 * 4 + 5 * 7)^2
		int part1 = int multiply(3,4);
		int part2 = int multiply(5,7);
		int sum1 = int add(part1,part2);
		int result1 = int square(sum1);
		
		System.out.println("Result 1 = "+ result1);
		
		// Expression 2: (4 + 7)^2 + (8 + 3)^2
		int sum2 = int add(4,7);
		int square1 = int square(sum2);
		
		int sum3 = int add(8,3);
		int square2 = int square(sum3);
		
		int result2 = int add(square1, square2);
		
		System.out.println("Result 2 = " + result2);
	}
}