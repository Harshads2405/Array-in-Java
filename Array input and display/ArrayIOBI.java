import java.io.BufferedReader;
import java.io.InputStreamReader;

class ArrayIOBI
{
    public static void main(String []args) throws Exception
    {
        int []ar = new int[5];

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("\n Enter array: ");
        for(int i=0 ; i<5 ; i++)
        {
            ar[i]=Integer.parseInt(br.readLine());
        }

        System.out.println("\n1. Array elements are: ");
        for(int i=0 ; i<ar.length ; i++)
        {
            System.out.print("   "+ar[i]);
        }

        System.out.println("\n2. Array elements are: ");
        for(int i:ar)
        {
            System.out.print("   "+i);
        }
    }
}
