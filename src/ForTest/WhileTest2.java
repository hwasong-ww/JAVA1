package ForTest;

import java.util.Scanner;
public class WhileTest2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n, i, sum;
        sum=0;

        while (true){
            System.out.println("정수 입력");
            n=scan.nextInt();
            if (n==0) break;
            sum=sum+n;
        }
        System.out.println(sum);

        do {
            System.out.println("정수 입력");
            n=scan.nextInt();
        }while (n!=0);
        System.out.println(sum);



        /*
        sum = 0; //for문 밖에서 초기화

        for (; ; ) {
            System.out.println("정수입력");
            n = scan.nextInt();
            if(n==0) break; //되면 종료 사실 이런 사례는 while문을 더 잘씀
            //for(;;)= for 문의 끝나지 않는 반복문
            sum = sum + n;
        }
        System.out.println(sum);

         */
    }
}
