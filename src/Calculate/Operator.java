package Calculate;// 산술 연산자 연습

public class Operator {
    public static void main(String[] args) {
        int a,b,c,d;
         a=10;
         b=3;
         c=a+b;
         d=a/b;
        System.out.println(a+","+b+","+c+","+d);


        //비트 연산자
       int j=10;
       int k=j<<1;

        //비교연산자
        boolean res; //ture, false
        res= a%2 !=0;
        System.out.println(res);

        //논리 연산자
        a=-1;
        b=1;
        res=++a>0 && ++b>0;
        System.out.println(res);

        //조건 연산자 a가 10~20 사이인가, b가 1,3,5 중 하나인가
        a=15;
        b=5;
        res= 10<=a && a<=20;
        res= b==1||b==3||b==5;
        System.out.println(res);

        //a는 짝수, b는 홀수
        a=10;
        b=4;
        res= a%2==0 && b%2 !=0;
        System.out.println(res);
    }
}
