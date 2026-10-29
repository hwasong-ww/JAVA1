package ForTest;

public class ForTest6 {
    public static void main(String[] args) {
        for (int i = 1; i <30 ; i++) {
            if (i%5==0) break;  //반복문 종료
            System.out.print(i+" ");
        }
        System.out.println("\n---------------------------");

        for (int i = 1; i <30 ; i++) {
            if (i%5==0) continue;//한번 건너뛰고 계속 진행
            System.out.print(i+" ");
        }
        System.out.println("\n---------------------------");

        for (int i = 1; i <30 ; i++) {
            if (i%5==0) return; //매서드 종료, 만나면 프로그램 종료
            System.out.print(i+" ");
        }
        System.out.println("\n---------------------------");
    }
}