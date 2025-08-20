public class Task10 {
    public static void main(String[] args) {
        boolean result = isMultible (15,5);
        System.out.println(result);

    }
    public static boolean isMultible (int n, int k) {
        if (n%k==0) return true;
        else return false;


    }
}
