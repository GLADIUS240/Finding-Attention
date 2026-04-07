import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;

import java.util.Set;

public class Tokenizer {
    public static void main(String[] args) {
        String fileName = "data.txt";
        String text = "";
        try {
            text = Files.readString(Paths.get(fileName));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Length of character: " + text.length());

        Set<Character> uniqueTokens = new HashSet<>();
        for (char c : text.toCharArray()) {
            uniqueTokens.add(c);
        }
        System.out.println("Number of unique tokens: " + uniqueTokens.size());
        Arrays.sort(uniqueTokens.toArray());
        for (char c : uniqueTokens) {
            System.out.print(c + "");
        }
    }
}
