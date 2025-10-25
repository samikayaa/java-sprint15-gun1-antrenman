package q5;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Her iki listeye de 1, 2, 3, 4, 5 sayılarını eklemenin otomatize edilmesi;
        for (int i = 1; i <= 5; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

            arrayList.remove(0); // ilk eleman
            arrayList.remove(arrayList.size() -1); // son eleman

            linkedList.remove(0);
            linkedList.remove(linkedList.size() -1);

            for (int i : arrayList) {
                System.out.println(i);
            }


            for (int i : linkedList) {
                System.out.println(i);
            }

        }
}


