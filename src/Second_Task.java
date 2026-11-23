import java.util.Scanner;
public class Second_Task {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String a = in.nextLine().toLowerCase();
        int b = 0;
        String vowels = "aeiuo";
        for (int i = 0; i < a.length(); i++) {
            char letter = a.charAt(i);
            if (Character.isLetter(letter) && vowels.indexOf(letter) == -1) {
                b++;
            }
        }
        System.out.println("Consonants = " + b);
    }
}
