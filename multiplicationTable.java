import java.util.Scanner;

public class multiplicationTable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number for table");
        int num=sc.nextInt();
        int i,j;
        for(i=1; i<=10; i++){
            System.out.println(num*i);
        }
    }
    
}
