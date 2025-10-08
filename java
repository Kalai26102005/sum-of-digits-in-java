import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner a=new Scanner(System.in);
        int b=a.nextInt();
        int sum=0;
        while(b>0){
            int m=b%10;
            sum =sum+m;
            b=b/10;
        }
        System.out.print(sum);
    }
}
