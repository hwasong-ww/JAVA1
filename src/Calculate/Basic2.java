package Calculate;

//기본 정수형 여러개 배워보기
//결과적으로는 int형을 기본으로 작성하여야 하는 것이 오류가 생길 확률이 적어진다.
public class Basic2 {
    public static void main(String[] args) {
        byte a;
        short b;
        int c;
        long d;
        a=127;
        a++;
        System.out.println(a);
        // a= a+1; 연산자의 순서가 생김, int형 숫자를 바이트에 넣는다는 연산식 자체가 잘못되었다.
        //오류가 생긴다 a=150;

        //c=10000000000000; //4바이트 이상을 넘어가서 생긴 오류 100억 이상 이 넘어 가면 안됨
        //c=100000000L; long형울 int현에 대입하려고 햐서 생긴오류
        d=10000000000L;
        System.out.println(d);

        /*실수형 , 소수점 아래가 있는경우 double이 기본형이다. */

        float e;
        double f;
        e= 1.6f;
        f=1.6;
        System.out.println(e);

        //문자형
        char g;
        g='A';
        g=65;

        System.out.println(g);

        //논리형 1바이트 자료형, 참, 거짓 상태를 저장할때 사용된다


    }
}