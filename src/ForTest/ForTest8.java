package ForTest;

import java.util.Scanner;

public class ForTest8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println(" 단 입력 ");
        int n= scan.nextInt();

        for (int i = 1; i <10 ; i++) {
            int sum= n*i; //을 안쓰고 밑에 바로 넣어도된다
            System.out.println(n+"*"+i+"="+sum);

        }


    }
}