package Lec_7;

import java.util.*;

public class Create_an_Acronym {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap cum tu: ");
        String phrase = sc.nextLine();

        String[] words = phrase.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)));
            }
        }

        System.out.println("Acronym: " + sb.toString());
    }
}
