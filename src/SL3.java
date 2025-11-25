public class SL3 {

    public static int sumLimit(int a, int b){
        int sum = a + b;
        if(String.valueOf(a).length() == String.valueOf(sum).length()) {
            //String.valueOf(number) converts an integer to a string
            //System.out.println(String.valueOf(a));
            //System.out.println(String.valueOf(a).length());
            return sum;
        }
        return a;
    }

    public static void main(String[] args) {

        System.out.println(sumLimit(2, 3)); // 5
        System.out.println(sumLimit(8, 3)); // 8
        System.out.println(sumLimit(8, 1)); // 9

    }
}
