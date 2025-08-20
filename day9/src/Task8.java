public class Task8 {
    public static void main(String[] args) {
        int resoult = max3(4, 9, 1);
        System.out.println(resoult);
    }

    public static int max3 (int a, int b, int c){
        if (a>=b && a>=c) return a;
        else if (b>=a && b>=c) return b;
        else return c;


        }


    }




