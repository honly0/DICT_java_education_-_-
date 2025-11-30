package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int water = 400;      // ml
        int milk = 540;       // ml
        int beans = 120;      // g
        int cups = 9;         // disposable cups
        int money = 550;      // $

        while (true) {
            System.out.println("Write action (buy, fill, take, remaining, exit): ");
            String action = sc.nextLine();

            switch (action) {
                case "buy" -> {
                    System.out.println("What do you want to buy?");
                    System.out.println("1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");

                    String choice = sc.nextLine();

                    switch (choice) {
                        case "1" -> { // espresso
                            if (water >= 250 && beans >= 16 && cups > 0) {
                                System.out.println("I have enough resources, making you a coffee!");
                                water -= 250;
                                beans -= 16;
                                cups--;
                                money += 4;
                            } else System.out.println("Not enough ingredients!");
                        }

                        case "2" -> { // latte
                            if (water >= 350 && milk >= 75 && beans >= 20 && cups > 0) {
                                System.out.println("I have enough resources, making you a coffee!");
                                water -= 350;
                                milk -= 75;
                                beans -= 20;
                                cups--;
                                money += 7;
                            } else System.out.println("Not enough ingredients!");
                        }

                        case "3" -> { // cappuccino
                            if (water >= 200 && milk >= 100 && beans >= 12 && cups > 0) {
                                System.out.println("I have enough resources, making you a coffee!");
                                water -= 200;
                                milk -= 100;
                                beans -= 12;
                                cups--;
                                money += 6;
                            } else System.out.println("Not enough ingredients!");
                        }

                        case "back" -> {} // просто возврат в меню
                    }
                }

                case "fill" -> {
                    System.out.println("Write how many ml of water you want to add:");
                    water += Integer.parseInt(sc.nextLine());

                    System.out.println("Write how many ml of milk you want to add:");
                    milk += Integer.parseInt(sc.nextLine());

                    System.out.println("Write how many grams of coffee beans you want to add:");
                    beans += Integer.parseInt(sc.nextLine());

                    System.out.println("Write how many disposable cups you want to add:");
                    cups += Integer.parseInt(sc.nextLine());
                }

                case "take" -> {
                    System.out.println("I gave you $" + money);
                    money = 0;
                }

                case "remaining" -> {
                    System.out.println("The coffee machine has:");
                    System.out.println(water + " ml of water");
                    System.out.println(milk + " ml of milk");
                    System.out.println(beans + " g of coffee beans");
                    System.out.println(cups + " disposable cups");
                    System.out.println("$" + money + " of money");
                }

                case "exit" -> {
                    return;
                }
            }
        }
    }
}
