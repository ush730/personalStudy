package chapter06;
import java.util.Scanner;

public class MemberService {
	Scanner scanner = new Scanner(System.in);
	
	boolean logIn(String id, String password) {
		if(id.equals("hong")&& password.equals("12345")) {
			return true;
		}else {
			return false;
		}
	}
	
	void logout(String id) {
		System.out.println(id+"님이 로그아웃하였습니다.");
	}
}
