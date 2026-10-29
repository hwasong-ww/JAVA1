package IfSwitch;

import java.util.Scanner;
public class SwitchTestG {

    public class Zodiac {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);

            System.out.print("출생연도를 입력하세요: ");
            int year = scan.nextInt();

            String[] zodiac = {
                    "원숭이", "닭", "개", "돼지",
                    "쥐", "소", "호랑이", "토끼",
                    "용", "뱀", "말", "양"
            };

            int index = Math.floorMod(year, 12);

            System.out.println(year + "년생은 "
                    + zodiac[index] + "띠입니다.");

            scan.close();
        }
    }

}
