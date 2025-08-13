
import java.util.Scanner;
class ArrayIOSI
{
    public static void main(String []args)
    {
        int []ar = new int[5];

        Scanner sc = new Scanner(System.in);

        System.out.println("\n Enter array: ");
        for(int i=0 ; i<5 ; i++)
        {
            ar[i]=sc.nextInt();
        }

        System.out.println("\n1. Array elements are: ");
        for(int i=0 ; i<ar.length ; i++)
        {
            System.out.print("   "+ar[i]);
        }
    }
}
