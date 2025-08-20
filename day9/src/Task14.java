public class Task14 {
    static int sumdigits(int n) {
        n = Math.abs(n);
        int sum =0;
        while (n>0) {
            sum += n%10;
            n /=10;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumdigits(10));
        System.out.println(sumdigits(125555));

    }
}
