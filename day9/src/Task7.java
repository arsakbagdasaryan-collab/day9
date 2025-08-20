public class Task7 {
    public static void main(String[] args) {
        int result = min2(8, 3);
        System.out.println(result);
    }


    public static int min2 (int a, int b){
        if (a>b) return b;
        return a;

    }
}
