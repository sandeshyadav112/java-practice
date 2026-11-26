import java.util.Scanner;
public class evenBetween1toN {
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the range");
    int r=sc.nextInt();
    int i=1;
    for(i=1;i<=r;i++){
        if(i%2==0){
            System.out.println(i);
        }
    }
    
}
}
