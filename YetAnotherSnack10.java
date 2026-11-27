import java.util.Scanner;
import java.util.Arrays;
public class YetAnotherSnack10{
	public static int[] alternatingConcatenation(int[] array1, int[] array2){
		int[] joinedArray = new int[array1.length + array2.length];
		for (int index = 0; index < (array1.length + array2.length); index+=2){
			joinedArray[index] = array1[index/2];
			joinedArray[index+1] = array2[index/2];
		}
		return joinedArray;
	}
	public static void main(String[] args){
		int[] a = {1,3,5,7};
		int[] b = {2,4,6,8};
		System.out.print(Arrays.toString(YetAnotherSnack10.alternatingConcatenation(a,b)));
	}
}