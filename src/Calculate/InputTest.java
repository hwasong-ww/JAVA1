package Calculate;/*
    키보드 입력 예제
 */
import java.util.Scanner; //1. 클래스 불러오기

public class InputTest {
    public static void main(String[] args) {
        //2. 객체 생성
        Scanner in = new Scanner(System.in);

        //3. 변수 준비
        int a, b, c;

        //4. 입력받아 사용
        System.out.print("정수 입력:");
        a = in. nextInt(); //숫자를 입력받을 때마다 입력해줘야하는데 in이라는 스캐너 변수고 nextInt는 입력받아와라 라는 뜻임
        System.out.print("정수 입력:");
        b = in. nextInt();

        c = a + b;
        System.out.println("결과는 " + c + "입니다.");

    }
}

