package IfSwitch;//키와 몸무게를 실수형으로 입력받고 BMI를 계산하여 출력
//BMI 계산=몸무게를 키의 제곱(미터단위)로 나누어서 계산한다.
//저체중:18.5미만/정상:18.5이상,23미만/과체중:23이상25미만/비만 25이상

import java.util.Scanner;

public class IfTest1 {
    public static void main(String[] args) {
        double H, W, bmi, h;
        System.out.println("키를 입력하세요.");
        Scanner height = new Scanner(System.in);
        H = height.nextDouble();
        h= H/100; //cm->m변환
        //height /=100으로 변수하나 추가하지 않고 가는것 줄임표현 사용

        Scanner weight = new Scanner(System.in);
        System.out.println("몸무게를 입력하세요.");
        W= weight.nextDouble();

        bmi= W/(h*h); //제곱은 따로 없음, 연산자 우선 순위 생각하고 연산자 사용
        System.out.println("bmi는 "+bmi+"입니다.");

        if (bmi<18.5)
            System.out.println("저체중입니다.");
        else if (18.5<= bmi && bmi<23) //bmi<23
            System.out.println("정상입니다.");
        else if (23<=bmi && bmi<25) //bmi<25
            System.out.println("과체중입니다.");
        else if (bmi>=25) //else로 사용가능
            System.out.println("비만입니다.");



    }
}
