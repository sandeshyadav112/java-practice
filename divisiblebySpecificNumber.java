import java.util.Scanner;
class divisiblebySpecificNumber{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int a=sc.nextInt();
        System.out.println("Enter a number to check that wheather it is divisible by"+a+" or Not");
        int c=sc.nextInt();
        if(c%a==0){
            System.out.println("divisible");
        }
        else{
            System.out.println("Not Divisible");
        }
    }
}