import java.util.Scanner;

class DemoCharArray
{
    public static void main(String []args)
    {
        char []ch;	// creates reference only
        char []ch1={'H','e','l','l','o'}; // init of character array

        Scanner sc = new Scanner(System.in);

        System.out.print("\n Enter the any string: ");
        String str=sc.nextLine();

        System.out.println("Entered String: "+str);

        ch=str.toCharArray();
        System.out.println("Converted String: ");

        for(char t : ch)
        {
            System.out.print(" "+t);
        }
    }
}
