import java.util.Scanner;

public class primenumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int a=sc.nextInt();
        if(a==1){
            System.err.println("Prime number");
        }
        int flag=0;
        for(int i=2; i<=a; i++){
            if(a%i==0){
                flag=flag+1;
            }
        }
        if(flag==1){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
        }
    }
    

