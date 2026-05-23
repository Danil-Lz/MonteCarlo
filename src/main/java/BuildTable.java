import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;
import java.util.Vector;

//Класс для вывода в таблицу с помощью Swing
public class BuildTable
{
    //Функция создания модели для таблицы
    private static DefaultTableModel buildTableModel(String[][] rs) {

        Vector<String> columnNames = new Vector<>(Arrays.asList("N","Результат", "Погрешность %", "Время"));
        Vector<Vector<Object>> data = new Vector<>();
        for (int i = 0; i < rs.length; i++) {
            Vector<Object> row = new Vector<>();
            for (int j = 0; j < rs[i].length; j++) {
                row.add(rs[i][j]);
            }
            data.add(row);
        }

        return new DefaultTableModel(data, columnNames);
    }
    //Функция создания окна и добавления в него таблицы
    public static void printTable(String[][] rs)
    {
        DefaultTableModel model = buildTableModel(rs);
        JTable table = new JTable(model);
        JDialog TableFrame = new JDialog((Frame) null, "Результаты тестов", true);
        TableFrame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        TableFrame.add(new JScrollPane(table));
        TableFrame.pack();
        TableFrame.setSize(600, 300);
        TableFrame.setVisible(true);
    }
}
