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
