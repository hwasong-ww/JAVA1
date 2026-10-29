package ForTest;

public class ForTest7 {
    public static void main(String[] args) {
        //중첩된 반복문
        out:
        for (int i=0; i<5;i++){
            in:
            for (int j = 0; j <5 ; j++) {
                if(i==j) break ; //break out; 이면 멈춤 out라벨링된곳
                //if(i==j) continue; -> 증감식으로 감 continue out이면 out라벨링된 곳 증감식으로 감
                //if(i==j) retrun;
                System.out.print(j);
            }
            System.out.println("    "+i+"end");
        }

    }
}