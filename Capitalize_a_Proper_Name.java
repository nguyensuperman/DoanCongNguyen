package Lec_7;

import java.util.*;

public class Capitalize_a_Proper_Name {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        String name = sc.nextLine();

        name = name.trim();
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : parts) {
            if (word.length() > 0) {
                sb.append(word.substring(0, 1).toUpperCase());
                sb.append(word.substring(1).toLowerCase());
                sb.append(" ");
            }
        }

        System.out.println("Ten chuan: " + sb.toString().trim());
    }
}
