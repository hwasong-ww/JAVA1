package Calculate;/* JaVA의 기본형*/

public class TypeTest1 {
    public static void main(String[] args) {
        int a;
        char b;
        double c;

        a=10;
        b=65; //'A','\u0041'(유니코드)
        c=3.52;
        System.out.println(b);
        System.out.println(a);
        System.out.println((int)'가');
        System.out.println(c);
        System.out.println('a'+1); //98이 나옴 a의 코드번호 97이어서 int로 자동계산됨
    }


}
