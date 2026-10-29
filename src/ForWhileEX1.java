
public class ForWhileEX1 {
    public static void main(String[] args) {
        int sum=0;
        int i=0;
        //EX) for
        for (i = 1; ; i++) {
            sum=sum+i;

            if (sum>4000)
                break;
        }
        System.out.println("1~"+i+"의 합계="+sum);

        while (sum<=4000){
            i++;
            sum=sum+i; //순서 잘 확인해보기
        }
        System.out.println("1~"+i+"의 합계="+sum);

        /* 교수님 풀이
        sum=n=0;
        while (sum<4000){
            ++n;
            sum+=n;
        }
        System.out.println("1~"+i+"의 합계="+sum);
         */
    }
}
