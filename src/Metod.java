import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Metod {
    public static void main(String[] args) {
        int[] number = new int[10];
        int[] number2 = new int[5];
        get(number, number2);
    }

    public static void get(int[] number, int[] number2) {
        int summa = 0;
        int summa2 = 0;
        Random random = new Random();
        for (int i = 0; i < number.length; i++) {
            number[i] = random.nextInt(1, 50);
            summa+=number[i];
        }
        for (int i = 0; i < number2.length; i++) {
            number2[i] = random.nextInt(50, 100);
            summa2+=number2[i];
        }
        System.out.println("birinci san" + Arrays.toString(number));
        System.out.println("ekinchi san" + Arrays.toString(number2));




        System.out.println("summa " + summa);
        System.out.println("summa 2 " + summa2);
        boolean b = summa == summa2;
        System.out.println("jyiyntyk : " +   b);
    }
}

//азмери 10 (1ден - 50го) чейинки рандом сандар менен
//        толтурулган массив жана размери 5 (50дон - 100го) чейинки
//        рандом сандар менен толтурулган дагы бир массив тузунуз.
//        Бир кайтаруучу метод туз, параметирине эки массив алып.
//                Биринчи массивдин элементтеринин суммасы менен экинчи
//        массивдин элементтеринин суммасын салыштырсын барабар
//        болсо true болбосо false кайтарсын
//        .