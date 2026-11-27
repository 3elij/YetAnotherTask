import java.util.Scanner;
import java.util.Arrays;
public class YetAnotherSnack7;
	public static boolean isPalindrome(String word){
		char[] letters = word.toCharArray();
		char[] copy = char[letters.length];
		int copyIndex = 0;
		for (int index = letters.length; index < 0; index++){
			letters[index] = copy[copyIndex];
			copyIndex++;
		}
		if (letters == copy){
			return true;
		}
		return false;
			
		