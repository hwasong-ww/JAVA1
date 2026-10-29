package Array;

import java.util.Scanner;

//SwitchTest3번 예제 다른 방식
public class ArrayTest3 {
    public static void main(String[] args) {
        Scanner Y = new Scanner(System.in);
        System.out.print("태어난 연도 입력:");
        int y =Y.nextInt();
        String name[]={"원숭이","닭","개","돼지","쥐","소",
                "호랑이","토끼","용","뱀","말","양"};
        System.out.println(name[y%12]+" 띠입니다.");
    }
}
