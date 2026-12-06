package problems.in_memory_sql_db;

import problems.in_memory_sql_db.model.ColumnMetadata;
import problems.in_memory_sql_db.model.DataType;
import problems.in_memory_sql_db.model.RowValue;
import problems.in_memory_sql_db.spi.Row;
import problems.in_memory_sql_db.spi.Storage;
import problems.in_memory_sql_db.spi.Table;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import static problems.in_memory_sql_db.spi.constraints.Constraints.*;
import static problems.in_memory_sql_db.spi.filter.Filters.*;

public class Main {

    public static final String KEY_STUDENT_NAME = "Student Name";
    public static final String KEY_MARKS = "Marks";
    public static final String KEY_GPA_PERCENTAGE = "GPA";
    public static final String KEY_STUDENTS = "Students";

    public static void main(String[] args) {
        Storage storage = new Storage();

        LinkedList<ColumnMetadata> columns = getColumnMetadata();
        Table students = storage.createTable(KEY_STUDENTS, columns);

        students.insert(Row.with(
                RowValue.of(KEY_STUDENT_NAME, "Uday"),
                RowValue.of(KEY_MARKS, 92),
                RowValue.of(KEY_GPA_PERCENTAGE, 90)
        ));

        students.tryInsert(Row.with(
                RowValue.of(KEY_STUDENT_NAME, "John"),
                RowValue.of(KEY_MARKS, 80),
                RowValue.of(KEY_GPA_PERCENTAGE, 900)
        ));

        students.tryInsert(Row.with(
                RowValue.of(KEY_STUDENT_NAME, null),
                RowValue.of(KEY_MARKS, 20),
                RowValue.of(KEY_GPA_PERCENTAGE, 70)
        ));

        students.tryInsert(Row.with(
                RowValue.of(KEY_STUDENT_NAME, "John"),
                RowValue.of(KEY_MARKS, 200),
                RowValue.of(KEY_GPA_PERCENTAGE, 900)
        ));

        students.tryInsert(Row.with(
                RowValue.of(KEY_STUDENT_NAME, "Gagan"),
                RowValue.of(KEY_MARKS, 20),
                RowValue.of(KEY_GPA_PERCENTAGE, 80)
        ));

        students.printAll();
        students.print(students.select(eq(KEY_MARKS, 20)));
        students.print(students.select(and(eq(KEY_MARKS, 20), eq(KEY_GPA_PERCENTAGE, 80))));
        students.print(students.select(or(eq(KEY_GPA_PERCENTAGE, 80), eq(KEY_GPA_PERCENTAGE, 90))));
        students.print(students.select(all()));

        students.delete(eq(KEY_STUDENT_NAME, null));
        students.printAll();

        students.update(eq(KEY_STUDENT_NAME, "Gagan"), Map.of(KEY_MARKS, 100));
        students.printAll();
    }

    private static LinkedList<ColumnMetadata> getColumnMetadata() {
        LinkedList<ColumnMetadata> columns = new LinkedList<>();
        columns.add(new ColumnMetadata(KEY_STUDENT_NAME, DataType.STRING, List.of(maxLengthOf(20))));
        columns.add(new ColumnMetadata(KEY_MARKS, DataType.INT, List.of(required(), rangeOf(0, 150))));
        columns.add(new ColumnMetadata(KEY_GPA_PERCENTAGE, DataType.INT, List.of(required(), rangeOf(1, 100))));
        return columns;
    }
}
