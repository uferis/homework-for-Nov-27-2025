public class HL1 {

    public static String middleTwo(String text){
        if(text.length() >= 2){
            int middle1 = (text.length() / 2) - 1;
            int middle2 = middle1 + 1;

            char char1 = text.charAt(middle1);
            char char2 = text.charAt(middle2);

            return Character.toString(char1).concat(Character.toString(char2));
        }
        return text;
    }

    public static void main(String[] args) {
        System.out.println(middleTwo("string"));
        System.out.println(middleTwo("code"));
        System.out.println(middleTwo("Practice"));
    }
}
