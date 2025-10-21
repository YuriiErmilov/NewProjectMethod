import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void leapYear(int year) {
        LocalDate yearNow = LocalDate.of(2021,1,1);
        boolean isLeapYear = yearNow.isLeapYear();
        if (isLeapYear) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not Leap Year");
        }
    }

    public static void deviseYear(int deviseYear, int clientOS) {
        int currentYear = LocalDate.now().getYear();
        String message;

        if (currentYear > deviseYear) {
            message = "Установите облегченную версию приложеня для ";
        } else {
            message =  "Установите версию приложения для ";
        }

        if (clientOS == 0) {
            message += "iOS по ссылке";
        } else {
            message += "Android по ссылке";
        }
        System.out.println(message);
    }

    public static void deliveryDistance (int deliveryDistance) {
        int days = 1;
        if (deliveryDistance < 20) {
            System.out.println("Доставка займет " + days);
        }
        if (deliveryDistance >= 20 && deliveryDistance < 60) {
            days += 1;
            System.out.println("Доставка займет " + days);
        }
       if (deliveryDistance < 100 ) {
           days += 2;
            System.out.println("Доставка займет " + days);
        }
    }

    public static void main(String[] args) {
        System.out.println("Task 1");
        leapYear(2015);
        System.out.println("Task 2");
        deviseYear(2015, 1);
        System.out.println("Task 3");
        deliveryDistance(95);

    }
}