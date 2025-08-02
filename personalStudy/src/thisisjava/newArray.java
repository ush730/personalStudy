package thisisjava;

import java.util.Arrays;

public class newArray {
	public static void main(String[] args) {
		int [][] array1 = {
				{95,86},
				{83, 92, 96},
				{78, 83,93, 87,88}
		};
		
		System.out.println(array1);
		System.out.println(array1[0].length);

		int[] array2 = {1, 5, 3, 8, 2};
		int max = array2[0];
	
	for(int i=0; i<=array2.length-1; i++) {
		if(array2[i]>max) {
			max = array2[i];
			System.out.println(max);
			Arrays.sort(array2);

		}
	}
	
	int[][] array = {
			{95, 86},
			{83, 92, 96},
			{78, 83, 93, 87, 88}
	};
	int sum = 0;
	for(int i =0; i<=array.length-1; i++) {
		for(int j = 0; j<array[i].length; j++) {
		 sum += array[i][j];
		 System.out.println("합계:"+sum);
		}
	}
		
	}
}
