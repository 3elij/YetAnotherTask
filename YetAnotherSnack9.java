import java.util.Scanner;
import java.util.Arrays;
public class YetAnotherSnack9{
	public static int[] concatenation(int[] array1, int[] array2){
		int[] joinedArray = new int[array1.length + array2.length];
		for (int index = 0; index < array1.length; index++){
			joinedArray[index] = array1[index];
		}
		for (int index = array1.length; index < (array1.length + array2.length); index++){
			joinedArray[index] = array2[index-array1.length];
		}
		return joinedArray;
	}
	public static void main(String[] args){
		int[] a = {1,2,3,4};
		int[] b = {3,4,5,6};
		System.out.print(Arrays.toString(YetAnotherSnack9.concatenation(a,b)));
	}
	
	
}