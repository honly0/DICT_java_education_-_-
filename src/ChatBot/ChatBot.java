import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {

        System.out.println("Hello! My name is MyBot.");
        System.out.println("I was created in 2025.");

        Scanner sc = new Scanner(System.in);

        System.out.println("Please, remind me your name.");
        String name = sc.nextLine();
        System.out.println("What a great name you have, " + name + "!");

        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");

        int rem3 = sc.nextInt();
        int rem5 = sc.nextInt();
        int rem7 = sc.nextInt();

        int age = (rem3 * 70 + rem5 * 21 + rem7 * 15) % 105;
        System.out.println("Your age is " + age + "; that's a good time to start programming!");
