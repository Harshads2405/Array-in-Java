class Init2dArray
{
    public static void main(String []args)
    {
        int [][]ar = { {12,34,45,56}, {11,22,33,44}, {10,20,30,40} };

        System.out.println("Array elements are");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<4;j++)
            {
                System.out.print("  "+ar[i][j]);
            }
            System.out.println();
        }
        System.out.println("\n Array elements are");
        for(int i=0;i<ar.length;i++)
        {
            for(int j=0;j<ar[i].length;j++)
            {
                System.out.print("  "+ar[i][j]);
            }
            System.out.println();
        }
    }
}
