import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int hours=in.nextInt();
        int minutes=in.nextInt();
        int total=360-hours-minutes;
        System.out.println(total);

    }
}