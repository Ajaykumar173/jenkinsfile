public class Pattern {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]); // input number

        for (int i = 1; i <= n; i++) {      // rows
            for (int j = 1; j <= i; j++) {  // columns
                System.out.print(i + " ");  // print row number i
            }
            System.out.println();           // new line after each row
        }
    }
}


