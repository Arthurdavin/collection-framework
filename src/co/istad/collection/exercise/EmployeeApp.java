package co.istad.collection.exercise;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Davin", 999.0));
        employees.add(new Employee("Kevin", 988.0));
        employees.add(new Employee("D.vin", 977.0));
        employees.add(new Employee("Dr.vin", 966.0));

        while (true) {
            Util.printAppMenu();
            int option;
            do {
                try {
                    System.out.print("Enter an option: ");
                    option = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Error: " + e.getMessage());
                    option = -1;
                }
            } while (option < 0 || option > 5);

            if (option == 0) System.exit(0);
//            0 vea run success and finish ber dak break vea der dol ah krom

            switch (option) {
                case 1 -> {
                    Util.printHeader("{Create Employee}");

                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    double salary;
                    while (true) {
                        try {
                            System.out.print("Enter salary: ");
                            salary = Double.parseDouble(scanner.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Salary must be number!");
                        }
                    }
                    Employee newEmp = new Employee(name, salary);
                    employees.add(newEmp);
                    System.out.println("Employee created successfully ✅");
                }
                case 2 -> {
                    Util.printHeader("{Update Employee}");
                    System.out.print("Enter id to update: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    boolean found = false;
                    for(Employee e: employees){
                        if(e.getId()==id){

                            System.out.print("Enter new Name: ");
                            e.setName(scanner.nextLine());

                            System.out.print("Enter new Salary: ");
                            e.setSalary(Double.parseDouble(scanner.nextLine()));

                            System.out.println("Update employee successfully ✅");
                            found = true;
                            break;
                        }
                    }
                    if (!found){
                        System.out.println("Employee not found or already deleted...!");
                    }
//                    for (int i = 0; i < employees.size(); i++) {
//                        if (employees.get(i).getId()==id) {
//                            System.out.print("Enter new Name: ");
//                            String name = scanner.nextLine();
//
//                            System.out.print("Enter new Salary: ");
//                            double salary = Double.parseDouble(scanner.nextLine());
//                            Employee employee = new Employee();
//                            employee.setId(id);
//                            employee.setName(name);
//                            employee.setSalary(salary);
//                            employees.set(i, employee);
//                            System.out.println("Update employee Successfully....!");
//                            break;
//                        } else {
//                            System.out.println("Employee not found or already deleted...!");
//                        }
//                    }
                }
                case 3 -> {
                    Util.printHeader("{Delete Employee}");
                    System.out.print("Enter id to delete: ");
                    int id = Integer.parseInt(scanner.nextLine());
//                    for(int i=0;i<employees.size();i++){
//                        if(employees.get(i).getId().equals(id)){
//                            employees.remove(i);
//                            break;
//                        }
//                    }
                    boolean removeEmp = employees.removeIf(e -> e.getId() == id);
                    if (removeEmp) {
                        System.out.println("Remove Employee successfully..!");
                    } else {
                        System.out.println("Employee not found...!");
                    }
                }
                case 4 -> {
                    Util.printHeader("{Employee Info}");
//                    for (Employee emp : employees) {
//                        System.out.println(emp);
//                    }
                    if (employees.isEmpty()){
                        System.out.println("NO employee found ");
                    }
                    else {
                        Util.table(employees);
                    }
                }
                case 5 -> {
                    Util.printHeader("{Search Employee by Id}");
                    System.out.print("Enter id to search: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    List<Employee> result = employees.stream().filter(e->e.getId()==id).toList();
                    if (result.isEmpty()){
                        System.out.println("Employee not found or already deleted");
                    }else {
                        Util.table(result);
                    }
                }
                default -> System.out.println("Invalid option");
            }
        }
    }
}
