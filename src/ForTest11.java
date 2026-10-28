public class ForTest11 {
    public static void main(String[] args) {

        for (int i = 1; i <10 ; i++) {
            for (int j = 1; j <4 ; j++) {
                System.out.print(j+"*"+i+"="+(i*j)+"    ");
                System.out.print((j+3)+"*"+(i+3)+"="+((i+3)*(j+3))+"   ");
            }

            System.out.println("   ");
            
        }

    }
}
