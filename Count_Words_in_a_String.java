package Lec_7;

import java.util.*;

public class Count_Words_in_a_String {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String input = sc.nextLine();

        input = input.trim();
        if (input.isEmpty()) {
            System.out.println("So tu trong chuoi la: 0");
            return;
        }

        String[] words = input.split("\\s+");
        System.out.println("So tu trong chuoi la: " + words.length);
    }
}
