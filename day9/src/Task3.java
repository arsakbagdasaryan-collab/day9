public class Task3 {
    public static void main(String[] args) {
        System.out.println(signOf(-9));
    }
    static int signOf (int n){
        if (n<0){
            return -1;
        }
        return 1;
    }
}
