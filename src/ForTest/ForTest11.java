package ForTest;

public class ForTest11 {
    public static void main(String[] args) {
        for (int k=1;k<10;k+=3) {
            for (int i = 1; i < 10; i++) {
                for (int j = k; j < k+3&&j<10; j++) {
                    System.out.print(j + "*" + i + "=" + (i * j) + "    ");
                }
                System.out.println("   ");
            }
            System.out.println("  ");

        }
    }
}
//k=1부터 9단 까지 3개씩 끊어서 시작할 단을 정하는 일
// i= 몇씩 곱할 건지
//j= 몇단인지