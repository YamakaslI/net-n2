public class Main {
    public static void main(String[] args) {
        // Объявляем переменные для входных данных и параметров программы
        int initialBalance = 300; // начальный счёт клиента
        int depositAmount = 1500; // сумма пополнения
        
        // Проверяем, превысила ли сумма пополнения порог в 1000 рублей
        if (depositAmount > 1000) {
            // Рассчитываем бонус: по 1 рублю за каждые полные 100 рублей пополнения
            int bonus = depositAmount / 100;
            int finalBalance = initialBalance + depositAmount + bonus;
            
            System.out.println("Итоговый счет: " + finalBalance + " рублей");
            System.out.println("Количество бонусных рублей: " + bonus + " рублей");
        } else {
            // Если сумма пополнения не превышает 1000 рублей, бонусов нет
            int finalBalance = initialBalance + depositAmount;
            
            System.out.println("Итоговый счет: " + finalBalance + " рублей ");
            System.out.println("Количество бонусных рублей: 0 рублей");
        }
    }
}