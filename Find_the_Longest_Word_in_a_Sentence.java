package Lec_7;

import java.util.*;

public class Find_the_Longest_Word_in_a_Sentence {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap cau: ");
        String sentence = sc.nextLine();

        String[] words = sentence.split("\\s+");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Tu dai nhat: " + longest);
    }
}
