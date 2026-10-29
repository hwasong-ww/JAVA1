package Array;

import java.util.Scanner;

//array EX_학생들의 점수를 배열에 입력
public class ArrayTest2 {
    public static void main(String[] args) {
        int score [] =new int [5];
        Scanner scan = new Scanner(System.in);

        //학생 점수 입력하여 배열에 저장
        int sum=0;
        int max=0;
        for (int i = 0; i <score.length ; i++) {
            System.out.print(i+"점수를 입력하세요: ");// for문 안에 있어야함
            score[i]=scan.nextInt();
            //잘 입력한 경우는 잘 나오는지, 아닐 경우에는 while문으로 넘어가는지 확인을 계속 헤줘야함
            // 입력 받을때 0~100점 이 아니면 다시 입력받는다.
            while (score[i]<0||score[i]>100) {
                System.out.println("0~100점 사이로 다시 입력하세요: ");
                score[i] = scan.nextInt();
            }

            sum+=score[i];

            if (score[i]>max)
                max=score[i];
        }
        //위의 for문에서 작성하면 입력받은 즉시 출력이 됨
        //한번에 입력받은 점수를 출력하려면 밖으로 빼서 다시 작성하기
        for (int i = 0; i < score.length; i++) {
            System.out.print(i+"번["+score[i]+"]  ");
        }
        //전체 학생의 총점
        System.out.println("\n합계: "+sum);
        //전체 학생의 평균 점수
        System.out.println("평균: "+sum/score.length);
        //최대값 구하기
        System.out.println("최댓값: "+max);
/*
        while (true){
            System.out.println(i+"번 점수: ");
            score[i]=scan.nextInt();
            if (score[i]<0&&score[i]>100) {
                break;
            }
            System.out.println("0~100점 사이로 다시 입력하세요:");


 */
    }
}
