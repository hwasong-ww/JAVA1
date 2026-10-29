package ForTest;//1-10까지의 합

public class ForTest3 {
    public static void main(String[] args) {
        int sum=0;

        for (int i = 1; i <11 ; i++) {
            sum=sum+i;

            if (i==10)
                System.out.println(i+"="+sum);
            else
                System.out.print(i+"+");

        }
        //System.out.println("sum="+ sum);
    }
}
