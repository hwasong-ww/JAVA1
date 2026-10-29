package IfSwitch;

public class SwitchTest1 {
    public static void main(String[] args) {
        int n=9;

        switch (n){
            case 1:
            case 3: //1,3같이 실행
                System.out.println("1선택");
                break;
            case 2: case 4:
                System.out.println("2선택");
                break;
            default:
                System.out.println("그 외");

        }
    }
}
