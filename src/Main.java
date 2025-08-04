import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] number = {4, 2, 3, 8, 9};
        can(number);

    }

    public static void can(int[] number) {
        System.out.println("koboituu");
        int[] massiv = new int[10];
        for (int i = 0; i < number.length; i++) {
            System.out.println(number[i] + "*" + "2" + "=" + (number[i] * 2));
            number[i] *= 2 ;
            for (int j = 0; j < massiv.length; j++) {
                massiv[i] = number[i];

            }
        }
        System.out.println(Arrays.toString(massiv));
    }
}


//    public static void ai(int number) {
//        if (number == 1) {
//            System.out.println("january 30-kun");
//        } else if (number == 2) {
//            System.out.println("February 28-kun ");
//        }else if (number == 3) {
//            System.out.println("Mach 31-kun");
//        }else if (number == 4) {
//            System.out.println("April 30-kun");
//        } else if (number == 5) {
//            System.out.println("May 31-kun ");
//        }else if (number == 6) {
//            System.out.println("june 30-kun");
//        }else if (number == 7) {
//            System.out.println("jule 31-kun");
//        }else if (number == 8) {
//            System.out.println("augast 31-kun");
//        } else if (number == 9) {
//            System.out.println("September 31-kun ");
//        }else if (number == 10) {
//            System.out.println("October 30-kun");
//        }else if (number == 11) {
//            System.out.println("November 31-kun");
//        }else if (number == 12) {
//            System.out.println("Desember 31-kun");
//        }else {
//            System.out.println("mynday ai jok");
//
//

//    public static void wort(int number, String word) {
//        for (int i = 0; i < number; i++) {
//            System.out.println(word);
//
//        }
//    }
//
//    public static void can(int number) {
//        if (number >= 0) {
//            System.out.println("on can" + number);
//        } else if (number < 0) {
//            System.out.println("ters san" + number);
//
//        }


//        Scanner scanner = new Scanner(System.in);
//        System.out.println("atyndy jaz");
//        String name = scanner.nextLine();
//
//        aty(name);
//    }

//        max(5, 4);
//        getword("java");

//      hello();
//      bye();
//        Scanner scanner=new Scanner(System.in);
//        System.out.println("butun san al:");
//        int number= scanner.nextInt();
//        if (number==1){
//           hello();
//        } else if (number==2) {
//           bye();
//        }
//    }public static void hello(){
//        System.out.println("hello");
//    }public static void bye(){
//        System.out.println("bye");

//    }public static void max(int a,int b){
//        System.out.println(a>b?a:b);
//    }public static void getword(String word){
//        System.out.println("helo"+word);


//    public static void aty(String name) {
//        System.out.println("helo" + name);
//    }



