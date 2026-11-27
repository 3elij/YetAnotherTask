import java.util.Scanner;
import java.util.Arrays;
public class YetAnotherSnack11{
	public static int[] alternatingConcatenation(int number){
		int counter = 0;
		int numberHolder = number;
		while(number != 0){
			number = number/10;
			counter++;
		}
		int[] array = new int[counter];
		int index = 0;
		while (numberHolder != 0){
			int power = (int)(Math.pow(10,counter-1));
			int digit = numberHolder/power;
			numberHolder = numberHolder%power;
			array[index] = digit;
			index++;
			counter--;
		}
		return array;
	}
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Input a number: ");
		int number = input.nextInt();
		System.out.print(Arrays.toString(YetAnotherSnack11.alternatingConcatenation(number)));
	}
}