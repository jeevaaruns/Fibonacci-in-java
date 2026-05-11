public class Fibonacci {
    public static void main(String[] args) {
        int n = 10; 
        int f1= 0; 
        int f2 = 1;
        
        System.out.print("Fibonacci Series till " + n + " terms: ");

        for (int i = 1; i <= n; ++i) {
            System.out.print(f1 + ", ");

            int nextTerm = f1 + f2;
            f1 = f2;
            f2 = nextTerm;
        }
    }
}
