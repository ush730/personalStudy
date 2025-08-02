package thisisjava;
import java.util.Scanner;

public class testSum {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int[] scores = null;
		int choice;
		int numStudent;
		int scoresList;
		boolean run = true;
	//	int maxnum = scores[0];
		double avgNum = 0;
		int sum = 0;
		
		while(run) {
			System.out.println("---------------------------------------------");
			System.out.println("1.학생수 | 2.점수입력 | 3.점수리스트 | 4.분석 | 5.종료");
			System.out.println("---------------------------------------------");
			System.out.print("선택>");
			choice = scanner.nextInt();
			if(choice == 1) {
				System.out.print("학생수>");
				numStudent = scanner.nextInt();
				scores = new int[numStudent];
			} else if(choice ==2) {
				for(int i=0; i<=scores.length-1; i++) {
					System.out.print("점수>");
					scoresList = scanner.nextInt();
					scores[i] = scoresList;
					System.out.println("scores"+"["+i+"]"+":"+scores[i]);
				}

			} else if(choice ==3 ) {
				System.out.println("선택>3");
				for(int i=0; i<=scores.length-1; i++) {
					System.out.println("scores"+"["+i+"]"+":"+scores[i]);
				}

			} else if(choice ==4) {
				int maxnum = 0;

				for(int i =0; i<=scores.length; i++) {
					maxnum = (maxnum<scores[i] ? scores[i]: maxnum);
					sum+= scores[i];
				}
				avgNum = (double) sum/scores.length;
				
				System.out.println("최대값"+maxnum);
				System.out.println("평균값"+avgNum);

			} else if(choice ==5) {
				System.out.println("프로그램 종료");
				run = false;
				break;
			}
			
		}
	}	
}