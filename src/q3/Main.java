package q3;

import java.util.LinkedList;
import java.util.List;

// ("Homo Deus", "Sapiens", "Neksus")

public class Main {
    public static void main(String[] args) {
        List<String> books = new LinkedList<>();

        books.add("Homo Deus");
        books.add("Sapiens");
        books.add("Neksus");

        for ( String i : books ) {
            System.out.println(i);
        }
    }
}
