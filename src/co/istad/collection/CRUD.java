package co.istad.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CRUD {
    public static void main(String[] args) {

//        List<String> names = new ArrayList<>();
//        names.add("Arthur Davin");
//        names.add("Arthur Kevin");
//        names.add("D.Vin");
//
//        System.out.println(names);
//        String firstElement = names.getFirst();
//        System.out.println(names.get(2));
//        System.out.println(firstElement);
//
//        names.set(0,"Chhay Davin");
//        System.out.println(names.getFirst());
//
//      List.of(...) creates an IMMUTABLE (read-only) list ❌
//        List<String> nameRemove = List.of(
//                "Chhay Davin", "Arthur Davin"
//        );
//
//        names.remove("D.Vin");
//        System.out.println(names);
//
//        System.out.println(nameRemove);
//
//        nameRemove.remove("Chhay Davin");
//        System.out.println(nameRemove);

        List<String> nameRemove = new ArrayList<>(
                List.of("Chhay Davin", "Arthur Davin","Kevin")
        );

        nameRemove.remove("Chhay Davin");
        System.out.println(nameRemove);
    }
}
