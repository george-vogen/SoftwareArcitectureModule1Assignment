package us.mattgreen;

import java.util.ArrayList;
import java.util.Scanner;

public class CreateAnimal {
    private ArrayList<Talkable> zoo;
    private Scanner scanner;

    public CreateAnimal(ArrayList<Talkable> zoo) {
        this.zoo = zoo;
        this.scanner = new Scanner(System.in);
    }

    public void addUserAnimal() {
        System.out.println("What type of animal would you like to create? (cat, dog, teacher)");
        String type;
        while (true) {
            System.out.print("Type: ");
            type = scanner.nextLine().trim().toLowerCase();
            if (type.equals("dog")) {
                createDog();
                break;
            } else if (type.equals("cat")) {
                createCat();
                break;
            } else if (type.equals("person")) {
                createTeacher();
                break;
            } else {
                System.out.println("Invalid type. Please enter 'cat', 'dog', or 'person'.");
            }
        }
    }

    private void createDog() {
        String name;
        boolean friendly;
        System.out.print("Enter name for the dog: ");
        name = scanner.nextLine().trim();

        while (true) {
            System.out.print("Is the dog friendly? (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            try {
                if (input.equals("y") || input.equals("yes")) {
                    friendly = true;
                    break;
                } else if (input.equals("n") || input.equals("no")) {
                    friendly = false;
                    break;
                } else {
                    throw new IllegalArgumentException("Expected y/n");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid entry: " + ex.getMessage());
            }
        }

        Dog dog = new Dog(friendly, name);
        zoo.add(dog);
        System.out.println("Added: " + dog.getName() + " (Dog)\n");
    }

    private void createCat() {
        String name;
        int mice;
        System.out.print("Enter name for the cat: ");
        name = scanner.nextLine().trim();

        while (true) {
            System.out.print("Enter the number of mice the cat has killed: ");
            String input = scanner.nextLine().trim();
            try {
                mice = Integer.parseInt(input);
                if (mice < 0) {
                    throw new IllegalArgumentException("Number of mice cannot be negative");
                }
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer: " + ex.getMessage());
            }
        }

        Cat cat = new Cat(mice, name);
        zoo.add(cat);
        System.out.println("Added: " + cat.getName() + " (Cat)\n");
    }

    private void createTeacher() {
        String name;
        int age;
        System.out.print("Enter name for the teacher: ");
        name = scanner.nextLine().trim();

        while (true) {
            System.out.print("Enter the age of the teacher: ");
            String input = scanner.nextLine().trim();
            try {
                age = Integer.parseInt(input);
                if (age < 0) {
                    throw new IllegalArgumentException("Age cannot be negative");
                }
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer: " + ex.getMessage());
            }
        }

        Teacher teacher = new Teacher(age, name);
        zoo.add(teacher);
        System.out.println("Added: " + teacher.getName() + " (Teacher)\n");
    }
}
