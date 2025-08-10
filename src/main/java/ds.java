import java.util.Scanner;
public class ds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入字符串：");
        String in = sc.nextLine();
       String out = qc(in);
        System.out.println("去重后的字符串是"+out);
    }
    public static String qc(String in) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < in.length(); i++) {
            char currentchar = in.charAt(i);
            boolean exits = false;

            for (int j = 0; j < result.length(); j++) {
                if (result.charAt(j) == currentchar) {
                    exits = true;
                    break;}
            }
            if (!exits) {
                result.append(currentchar);
            }
        }
            return result.toString();
        }

    }