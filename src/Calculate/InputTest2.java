package Calculate;
/*
거스름돈 계산기
물건 가격, 받은 금액을 입력받아 거스름돈을 계산하여 출력한다.
*/

import java.util.Scanner;

public class InputTest2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a,b,c;

        System.out.println("상품 가격 입력: ");
        a = scanner.nextInt();

        System.out.println("받은 금액 입력: ");
        b = scanner.nextInt();

        c=b-a;
        //계산값이 - 일 수 없으니 그 오류의 계산도 생각해야함
        System.out.println("거스름 돈은 "+c+" 원 입니다.");

    }
}
