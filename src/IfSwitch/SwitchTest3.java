package IfSwitch;
//태어난 연도 입력 받기(2000)
import java.util.Scanner;

public class SwitchTest3 {
    public static void main(String[] args) {
        Scanner Y = new Scanner(System.in);
        System.out.print("태어난 연도 입력:");
        int y =Y.nextInt();
        //스트링 변수를 추가해서 사용해보기
        String a =null;

        //만 나이가 아님
        System.out.println("나이는 "+ (2026-(y-1)+"살 입니다."));
        switch (y%12){
            case 0-> a= "원숭이";
            case 1-> a="닭";
            case 2 -> a="개";
            case 3-> a="돼지";
            case 4 -> a="쥐";
            case 5-> a="소";
            case 6-> a="호랑이";
            case  7-> a="토끼";
            case 8-> a="용";
            case 9-> a="뱀";
            case 10-> a="말";
            case 11->a= "양";
            //System.out.println( a + "입니다."); //오류가 생김
            /* 최초 변수 선언후 뭐가 들어있는지
             모르는 상테로 출력하라니까 오류가 생김 초기값을 지정해줘야함*/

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
