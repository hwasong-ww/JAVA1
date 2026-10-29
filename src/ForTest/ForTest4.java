package ForTest;

import java.util.Scanner;

public class ForTest4 {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        System.out.println("정수를 입력하세요");
        int a= scan.nextInt();
        System.out.println("정수를 입력하세요");
        int b= scan.nextInt();
        int sum=0;
        for (int i= a; i<= b; i++) {
            sum=sum+i;
        }
        System.out.println("입력받은 숫자의 사이 합은=  "+ sum);
    }
}
 /* 교수님 다른 예시
        int n,i, sum;
        sum=0; //for문 밖에서 초기화
        for (i-0;i<5; i++){
            System.out.println("정수입력");
            n=scan.nextInt();
            sum=sum+n;
        }
        System.out.println();
        i=0 ->초기화 해줘야함
         */