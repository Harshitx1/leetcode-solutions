import java.util.*;
public class Mian{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=2){
            System.err.println(n);
            return;
        }
        int a=1,b=2,c=0;
        for (int i=3;i<=n;i++){
             c=a+b;
             a=b;
             b=c;
        }
        System.out.println(c);
    }
}
