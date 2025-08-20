public class Task2{
    public static void main(String[] args) {
        boolean result = isOdd(7);
        System.out.println(result);

    }
    static boolean isOdd(int n) {
        if (n%2!=0) {
            return true;
        }
        return false;
    }

}