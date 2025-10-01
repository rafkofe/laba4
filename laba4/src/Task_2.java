import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task_2 {
    public static void main(String[] args) {
        // Создайте для каждого месяца свой список: january, february, march, may, june, november.
        ArrayList<Integer> january = new ArrayList<>();
        january.add(1);
        january.add(7);

        ArrayList<Integer> february = new ArrayList<>();
        february.add(23);

        ArrayList<Integer> march = new ArrayList<>();
        march.add(8);

        ArrayList<Integer> may = new ArrayList<>();
        may.add(1);
        may.add(9);

        ArrayList<Integer> june = new ArrayList<>();
        june.add(12);

        ArrayList<Integer> november = new ArrayList<>();
        november.add(4);
        //Ключи хеш-таблицы stateHolidays должны быть строкового типа — String, а значения — списки из целых чисел ArrayList<Integer>.
        HashMap<String, ArrayList<Integer>> holidays = new HashMap<>();
        holidays.put("Январь", january);
        holidays.put("Февраль", february);
        holidays.put("Март", march);
        holidays.put("Май", may);
        holidays.put("Июнь", june);
        holidays.put("Ноябрь", november);

        // Запутанный, но автоматизированный вывод HashMap
        for (Map.Entry<String, ArrayList<Integer>> holiday : holidays.entrySet()) {
            StringBuilder dates = new StringBuilder();
            int arrayListSize = holiday.getValue().size();
            for (var item : holiday.getValue()) {
                if (arrayListSize > 1 && holiday.getValue().indexOf(item) < arrayListSize - 1)
                    dates.append(item).append(", "); // Вместо += у строки append, вместо == equals
                else
                    dates.append(item);
            }
            System.out.println(holiday.getKey() + " - " + dates);
        }

    }
}
