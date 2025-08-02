package thisisjava;

public class int3 {
	public static void main(String[] args) {
		int j=3;
		int sum = 0;

		for(int i=1; i<=33; i++) {
			int k = i*j;
			 sum += k;
		}
		System.out.println("3의 배수 총합: "+sum);
	}

}
