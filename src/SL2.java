public class SL2 {

    public static boolean inOrderEqual(int a, int b, int c, boolean equalOk){

        if(equalOk && (a <= b && b <= c)){
            return true;
        }

        return a < b && b < c;
    }

    public static void main(String[] args) {
        System.out.println(inOrderEqual(2, 5, 11, false));
        System.out.println(inOrderEqual(5, 7, 6, false));
        System.out.println(inOrderEqual(5, 5, 7, true));
    }
}
