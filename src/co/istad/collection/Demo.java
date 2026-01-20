package co.istad.collection;

import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
@ToString
public class Demo {
    public static void main(String[] args) {

        List<String> names= new ArrayList<>();
        List<Double> salaries = List.of(100.2,2200.9,300.0);
//        List<String> usernames = new ArrayList<>(){{}};
        List<Double> heights = new ArrayList<>();
        List<Product> products = List.of(
                new Product(1,"Macha",1.9),
                new Product(2,"Green tea",2.5),
                new Product(3,"Vital",1.0)
        );



        names.add("Davin");
        names.add("Arthur Davin");
        names.add("Arthur D.vin");
        names.add(1,"Kevin");

        for (String name : names) {
            System.out.print(name+ " ");
        }

        heights.add(1.3);

        Product product =new Product();
        product.setId(1);
        product.setName("Coca");
        product.setPrice(1.5);
        Product product2 =new Product();
        product2.setId(1);
        product2.setName("Coca");
        product2.setPrice(1.5);
        Product product3 = new Product(1,"String",1.9);

//        products.add(product);
//        products.add(product2);
//        products.add(product3);

//        System.out.println(names);
        System.out.println(names.get(2));
        System.out.println(names.getFirst());
        System.out.println(names.getLast());


        System.out.println(products);
//        System.out.println(product);
//        System.out.println(product2);
//        System.out.println(product3);
    }
}
