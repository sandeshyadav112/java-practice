import java.util.Scanner;
public class datatypes {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a byte\t");
        byte a=sc.nextByte();
        System.out.println(a);

         System.out.print("Enter a short\t");
        short b=sc.nextShort();
        System.out.println(b);

        System.out.println("Enter a int \t");
        int c=sc.nextInt();
        System.out.println(c);

        System.out.println("Enter a long\t");
        long d=sc.nextLong();
        System.out.println(d);

        System.out.println("Enter a float\t");
        float e=sc.nextFloat();
        System.out.println(e);

        System.out.println("Enter a Double \t");
        double f=sc.nextDouble();
        System.out.println(f);

        System.out.println("Enter a char\t");
        char g=sc.next().charAt(0);
        System.out.println(g);

       /*  System.out.println("Enter a boolean \t");
        boolean h=sc.nextBoolean();
        System.out.println(h);*/

        System.out.println("Enter a string \t");
        String i=sc.next();
        System.out.println(i);

            System.out.println("Enter a string \t");
        String j=sc.nextLine();
        System.out.println(j);
    }

    
}
