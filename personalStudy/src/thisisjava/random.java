package thisisjava;

import java.util.Scanner;


public class random {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int input = 0;
		int output = 0;
		String inputString;
		String inputInt;
		int i = 0;			

		do {
			System.out.println("-------------------------------------");
			System.out.println("1. 예금, 2. 출금, 3. 잔고, 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택>");
			inputString = scanner.nextLine();
			if("1".equals(inputString)) {
				i= 1;
				System.out.print("선택>"+i);
				System.out.print("예금액>");
				inputInt = scanner.nextLine();
				input = Integer.parseInt(inputInt);
				System.out.println("예금액>"+input);
			} else if("2".equals(inputString)) {
				i= 2;
				System.out.print("선택>"+i);
				System.out.print("출금액>");
				inputInt = scanner.nextLine();
				output = Integer.parseInt(inputInt);	
				System.out.println("출금액>"+output);

			} else if("3".equals(inputString)) {
				i= 3;
				System.out.print("선택>"+i);
				System.out.println("잔고>"+(input-output));

			}else if("4".equals(inputString)) {
				i= 4;
				System.out.println("선택>"+i);
				System.out.println("종료");

				}
			
		} while(!inputString.equals("4"));



	
}}
