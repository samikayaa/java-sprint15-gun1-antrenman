package q4;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

//1. Bir ArrayList ve bir LinkedList oluşturun.
//2. Her iki listeye de sırasıyla "A", "B", "C" harflerini ekleyin.
//3. İki listeyi de sırayla yazdırın ve sonuçları karşılaştırın.


public class Main {
    public static void main(String[] args) {
        List<String> arrayList = new ArrayList<>();
        List<String> linkedList = new LinkedList<>();

        arrayList.add("A");
        arrayList.add("B");
        arrayList.add("C");

        linkedList.add("A");
        linkedList.add("B");
        linkedList.add("C");

        for ( String i : arrayList) {
            System.out.println(i);
        }

        for ( String i : linkedList) {
            System.out.println(i);
        }

    }
}

