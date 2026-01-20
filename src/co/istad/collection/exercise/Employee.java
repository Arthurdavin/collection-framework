package co.istad.collection.exercise;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Employee {

    private static int nextId = 1;

    private Integer id;
    private String name;
    private Double salary;

    public Employee(String name,Double salary){
        this.id =nextId++;
        this.name = name;
        this.salary = salary;
    }
}
