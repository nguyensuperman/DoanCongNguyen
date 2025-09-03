package Lec_7;

import java.util.*;

public class Reverse_the_Words_in_a_Sentence {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap cau: ");
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i != 0) {
                sb.append(" ");
            }
        }

        System.out.println("Cau sau khi dao nguoc: " + sb.toString());
    }
}
