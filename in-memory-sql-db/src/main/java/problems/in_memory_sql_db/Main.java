package problems.in_memory_sql_db;

import problems.in_memory_sql_db.model.ColumnMetadata;
import problems.in_memory_sql_db.model.DataType;
import problems.in_memory_sql_db.model.RowValue;
import problems.in_memory_sql_db.spi.Row;
import problems.in_memory_sql_db.spi.Storage;
import problems.in_memory_sql_db.spi.Table;
import problems.in_memory_sql_db.spi.constraints.MaxLengthConstraint;
import problems.in_memory_sql_db.spi.constraints.RangeConstraint;
import problems.in_memory_sql_db.spi.constraints.RequiredConstraint;

import java.util.LinkedList;
import java.util.List;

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
                RowValue.of(KEY_GPA_PERCENTAGE, 900)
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

        students.selectAll();
        students.printAll();
    }

    private static LinkedList<ColumnMetadata> getColumnMetadata() {
        MaxLengthConstraint maxLength = new MaxLengthConstraint(20);
        RangeConstraint range = new RangeConstraint(0, 150);
        RangeConstraint percentageRange = new RangeConstraint(1, 100);
        RequiredConstraint required = new RequiredConstraint();

        LinkedList<ColumnMetadata> columns = new LinkedList<>();
        columns.add(new ColumnMetadata(KEY_STUDENT_NAME, DataType.STRING, List.of(required, maxLength)));
        columns.add(new ColumnMetadata(KEY_MARKS, DataType.INT, List.of(required, range)));
        columns.add(new ColumnMetadata(KEY_GPA_PERCENTAGE, DataType.INT, List.of(required, percentageRange)));
        return columns;
    }
}
