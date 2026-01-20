package co.istad.collection.exercise;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class Util {
    public static void printAppMenu() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_DOUBLE_BOX);
        table.setColumnWidth(0, 50, 100);
        table.addCell("====={[Employee Management]}=====", cellStyle);
        table.addCell("1. Create Employee 2. Update Employee  3. Delete Employee 4. Get All Employee", cellStyle);
        table.addCell("5. Get Employee by ID 0. Exit", cellStyle);
        print(table.render(), true);
    }
    public static void printHeader(String text) {
        Table table = new Table(1,
                BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell(text);
        print(table.render(), true);
    }

    public static void print(String text, boolean isNewLine) {
        if (isNewLine) {
            System.out.println(text);
        } else {
            System.out.print(text);
        }
    }

    public static void table(List<Employee> employeeList) {

        if (employeeList == null || employeeList.isEmpty()) {
            print("No employee data to display ❌", true);
            return;
        }

        CellStyle headerStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        CellStyle centerStyle = new CellStyle(CellStyle.HorizontalAlign.center);

        Table table = new Table(3, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        // column width (min, max)
        table.setColumnWidth(0, 5, 8);     // ID
        table.setColumnWidth(1, 20, 30);   // Name
        table.setColumnWidth(2, 10, 15);   // Salary

        // Header
        table.addCell("ID", headerStyle);
        table.addCell("Name", headerStyle);
        table.addCell("Salary", headerStyle);

        // Body
        for (Employee e : employeeList) {
            table.addCell(String.valueOf(e.getId()), centerStyle);
            table.addCell(e.getName(), centerStyle);
            table.addCell(String.format("%.2f", e.getSalary()), centerStyle);
        }

        print(table.render(), true);
    }

}
