package IfSwitch;
//태어난 연도 입력 받기(2000)
import java.util.Scanner;

public class SwitchTest2 {
    public static void main(String[] args) {
        Scanner Y = new Scanner(System.in);
        System.out.print("태어난 연도 입력:");
        int y =Y.nextInt();
        //만 나이가 아님
        System.out.println("나이는 "+ (2026-(y-1)+"살 입니다."));
        switch (y%12){
            case 0-> System.out.println("원숭이");
            case 1-> System.out.println("닭");
            case 2 -> System.out.println("개");
            case 3-> System.out.println("돼지");
            case 4 -> System.out.println("쥐");
            case 5-> System.out.println("소");
            case 6-> System.out.println("호랑이");
            case  7-> System.out.println("토끼");
            case 8-> System.out.println("용");
            case 9-> System.out.println("뱀");
            case 10-> System.out.println("말");
            case 11-> System.out.println("양");

        }
        int s=y%12;
        if (s==0)
            System.out.println("원숭이");
        else if (s==1)
            System.out.println("닭");
        else if (s==2)
            System.out.println("개");
        else if(s==3)
            System.out.println("돼지");
        else if(s==4)
            System.out.println("쥐");
        else if(s==5)
            System.out.println("소");
        else if(s==6)
            System.out.println("호랑이");
        else if(s==7)
            System.out.println("토끼");
        else if(s==8)
            System.out.println("용");
        else if(s==9)
            System.out.println("뱀");
        else if(s==10)
            System.out.println("말");
        else if(s==11)
            System.out.println("양");
    }
}
