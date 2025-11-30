package CoffeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    private final Scanner scanner;
    private MachineState currentState;
    private int water;
    private int milk;
    private int coffee;
    private int cups;
    private int money;

    public CoffeeMachine() {
        this.scanner = new Scanner(System.in);
        this.currentState = new ChoosingActionState();
        this.water = 400;
        this.milk = 540;
        this.coffee = 120;
        this.cups = 9;
        this.money = 550;
    }

    public void processInput(String input) {
        currentState = currentState.handleInput(input, this);
    }

    // Геттеры и сеттеры
    public int getWater() { return water; }
    public void setWater(int water) { this.water = water; }

    public int getMilk() { return milk; }
    public void setMilk(int milk) { this.milk = milk; }

    public int getCoffee() { return coffee; }
    public void setCoffee(int coffee) { this.coffee = coffee; }

    public int getCups() { return cups; }
    public void setCups(int cups) { this.cups = cups; }

    public int getMoney() { return money; }
    public void setMoney(int money) { this.money = money; }

    public Scanner getScanner() { return scanner; }

    public static void main(String[] args) {
        System.out.println("Write action (buy, fill, take, remaining, exit):");
        CoffeeMachine machine = new CoffeeMachine();

        while (true) {
            String input = machine.getScanner().nextLine();
            machine.processInput(input);
        }
    }
}