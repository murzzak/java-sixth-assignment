import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String a = in.nextLine().trim();
        if (a.isEmpty()) {
            System.out.println("Words = 0");
            return;
        }
        String[] c = a.split("\\s+");
        System.out.println("Words = " + c.length);
    }
}
