package Array;

public class ArrayTest1 {
    public static void main(String[] args) {
        //기본자료형
        int i; //변수:변하는 수
        double d;

        //class
        String s;

        i=10;
        d=1.234;
        s="abcd";
        //''문자로 인식해 컴퓨터 언어로 바뀌어서 저장됨
        //""문자열로 인식해 문자를 저장

        //배열
        int at[]=new int[5]; //참조 변수 =new 자료형
        double ar2[]=new double[3];
        int ar[]={10,20,30,40,50};//배열의 변수와 값을 한번에 생성

        System.out.println(at[0]);
        System.out.println(at[1]);

        int sum=0;
        for (i=0; i<ar.length;i++) {
            System.out.print(ar[i]+" ");
            sum+=ar[i];
        }
        System.out.println("\nTotal: "+sum);
    }

}
