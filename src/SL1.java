public class SL1 {

    public static int blackjack(int value1, int value2) {
        if (value1 > 0 && value2 > 0){
            if(value1 > 21 && value2 > 21){
                return 0;
            }

            if(value1 > 21){
                return value2;
            } else if (value2 > 21) {
                return value1;
            }

            if(value1 >= value2){
                return value1;
            }
            return value2; // because if all others fail this one has to be true
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(blackjack(19, 21)); // 21
        System.out.println(blackjack(21, 19)); // 21
        System.out.println(blackjack(19, 22)); // 19

    }
}
