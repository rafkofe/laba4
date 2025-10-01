import java.util.HashMap;
import java.util.Map;

public class Task_1 {
    public static void main(String[] args) {
        HashMap<String, Double> orders = new HashMap<>();
        orders.put("Иван И.", 4345.5);
        orders.put("Ольга С.", 76564.43);
        orders.put("Александр Т.", 1234.86);
        orders.put("Александр Р.", 23432.87);
        orders.put("Екатерина О.", 1034753.6);
        orders.put("Ярослав В.", 450.0);

        double totalSum = 0.0; //Необходимо инициализировать переменную
        for (Map.Entry<String, Double> item : orders.entrySet()) // На метаните есть как перебрать коллекцию,
            //самому было проблематично догодаться, пытался переменную типа double в цикле заводить, а не Map.Entry
            totalSum += item.getValue();
        System.out.println("Всего было совершено заказов на сумму: " + totalSum);
    }
}
