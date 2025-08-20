public class Task4 {
    public static void main(String[] args) {
        System.out.println(clamp0to100(145));

    }
    static int clamp0to100 (int n){
        if (n<0) {
            return 0;
        } else if (n>100) {
            return 100;
        }
        return n;

    }
}








