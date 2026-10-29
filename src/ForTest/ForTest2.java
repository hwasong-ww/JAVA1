package ForTest;//10 20 30 40 50
//1 3 5 7  9
//10 11 12 13 14
//1 10 100 1000 10000


public class ForTest2 {
    public static void main(String[] args) {
        for (int i = 10; i<=50; i+=10) { // =가 먼저인지 +가 먼저인지 확인
            System.out.print(i+"  ");
        }
        /* 조건식에 연산을 넣는게 아닌 출력에 넣어도 된다.
        for (int i = 1; i <5 ; i++) {
            System.out.print((i*10)+"  ");
        }
        */

        System.out.println("종료");

        for (int i = 1; i < 10; i+=2) {
            System.out.print(i+"  ");
        }
        System.out.println("종료");

        for (int i = 10; i <15 ; i++) {
            System.out.print(i+ "  ");
        }
        System.out.println("end");

        for (int i = 1; i <=10000 ; i*=10) {
            System.out.print(i+ "  ");
        }
        System.out.println("end");
    }
}
