package problems.in_memory_sql_db;

import problems.in_memory_sql_db.model.ColumnMetadata;
import problems.in_memory_sql_db.model.DataType;
import problems.in_memory_sql_db.model.RowValue;
import problems.in_memory_sql_db.spi.Row;
import problems.in_memory_sql_db.spi.Storage;
import problems.in_memory_sql_db.spi.Table;

import java.util.LinkedList;
import java.util.List;

public class Main {

    public static final String KEY_STUDENT_NAME = "Student Name";
    public static final String KEY_MARKS = "Marks";
    public static final String KEY_GPA = "GPA";
    public static final String KEY_STUDENTS = "Students";

    public static void main(String[] args) {
        Storage storage = new Storage();


        LinkedList<ColumnMetadata> columns = new LinkedList<>();
        columns.add(new ColumnMetadata(KEY_STUDENT_NAME, DataType.STRING));
        columns.add(new ColumnMetadata(KEY_MARKS, DataType.NUMBER));
        columns.add(new ColumnMetadata(KEY_GPA, DataType.NUMBER));

        Table students = storage.createTable(KEY_STUDENTS, columns);
        students.insert(Row.with(
                RowValue.of(KEY_STUDENT_NAME, "Uday"),
                RowValue.of(KEY_MARKS, 92),
                RowValue.of(KEY_GPA, 8.8D)
        ));

        List<Row> allStudents = students.selectAll();
        System.out.println("allStudents = " + allStudents);

    }
}
