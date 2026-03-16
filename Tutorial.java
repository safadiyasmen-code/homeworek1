
import java.util.Scanner;
import java.util.Random;

/**
 *   שם : יסמין ספדי - מאגי סאחורי
 *  ת.ז: 327711214 - 216055582
 * הערה:מחלקה זו מאפשרת לתלמיד לתרגל תרגילי חיבור, חיסור וכפל.
 */

public class Tutorial {
public static void main(String[] args) {


    Scanner input = new Scanner(System.in);
    Random rand = new Random();

    int correct = 0;

    System.out.println("Welcome to practice. Solve the exercises.");

    for (int i = 0; i < 10; i++) {

        int a = rand.nextInt(10) + 1;
        int b = rand.nextInt(10) + 1;
        int op = rand.nextInt(3);

        int answer = 0;
        String sign = "";

        if (op == 0) {
            answer = a + b;
            sign = "+";
        } else if (op == 1) {
            answer = a - b;
            sign = "-";
        } else {
            answer = a * b;
            sign = "*";
        }

        System.out.println(a + " " + sign + " " + b + " = ?");
        int user = input.nextInt();

        if (user != answer) {

            System.out.println("Try again: " + a + " " + sign + " " + b + " = ?");
            user = input.nextInt();

            if (user != answer) {

                System.out.println("The correct answer is: " + answer);
                continue;
            }
        }

        System.out.println("Well done!");
        correct++;
    }

    System.out.println("You correctly solved " + correct + " exercises out of 10!");

    if (correct == 10)
        System.out.println("Excellent!");
    else if (correct == 9)
        System.out.println("Very Well!");
    else if (correct >= 7)
        System.out.println("Good!");
    else
        System.out.println("You need to practice more!");
}

}
