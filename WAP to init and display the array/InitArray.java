class InitArray {
    public static void main(String[] args) {
        int[] x = {12, 45, 83, 42, 39, 78};

        System.out.println("\n1. Array elements are: ");
        for (int i = 0; i < 6; i++) {
            System.out.print("   " + x[i]);
        }

        System.out.println("\n2. Array elements are: ");
        for (int i = 0; i < x.length; i++) {
            System.out.print("   " + x[i]);
        }

        // using for-each loop
        System.out.println("\n3. Array elements are: ");
        for (int value: x) {
            System.out.print("   " + value);
        }
    }
}
