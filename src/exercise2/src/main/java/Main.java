import Animal.Animal;
import Animal.Dog;
import Animal.Cat;
import Animal.Hamster;
import Animal.GuineaPig;
import Animal.Herbivore;
import Animal.Omnivore;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int countPets;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the quantity of pets: ");

        countPets = inputNumber(scanner);

        if(countPets <= 0 ) {
            System.out.println("Input error. Quantity of pets <= 0");

        }
        else {
            List<Animal> pets = new ArrayList<Animal>();

            for(int i = 0; i < countPets; i++) {
                Animal pet = createPet(scanner);

                if (pet != null) {
                    pets.add(pet);
                }
            }

            printHerbivores(pets);
            printOmnivores(pets);
        }
        
        scanner.close();
    }

    private static int inputNumber(Scanner scanner) {
        int number = 0;

        boolean checkInput = false;

        do {
            try {
                number = scanner.nextInt();
                checkInput = true;
            } catch(InputMismatchException exception) {
                System.out.println("Could not parse a number. Please, try again");
                scanner.nextLine();
            }
        }
        while(!checkInput);

        scanner.nextLine();

        return number;
    }

    private static Animal createPet(Scanner scanner) {
        String petType;

        System.out.print("Input pet type (dog/cat/hamster/guinea): ");
        petType = scanner.nextLine().trim().toLowerCase();

        if (!petType.equals("dog") && !petType.equals("cat") && !petType.equals("hamster") && !petType.equals("guinea")) {
            System.out.println("Incorrect input. Unsupported pet type");

            return null;
        }

        System.out.print("Input pet name: ");
        String petName = scanner.nextLine().trim();

        if (petName.isEmpty()) {
            System.out.println("Incorrect input. Pet name cannot be empty.");
            return null;
        }

        System.out.print("Input pet age: ");
        int petAge = inputNumber(scanner);

        if (petAge <= 0) {
            System.out.println("Incorrect input. Age <= 0");
            return null;
        }

        switch (petType) {
            case "dog":
                return new Dog(petName, petAge);
            case "cat":
                return new Cat(petName, petAge);
            case "hamster":
                return new Hamster(petName, petAge);
            case "guinea":
                return new GuineaPig(petName, petAge);
            default:
                System.out.println("Unexpected pet type encountered.");
                return null;
        }
    }


    private static void printHerbivores(List<Animal> pets) {
        boolean foundHerbivores = false;
        for (Animal pet : pets) {
            if (pet instanceof Herbivore) {
                foundHerbivores = true;
                System.out.println(pet);
            }
        }
        if (!foundHerbivores) {
            System.out.println("No herbivores found.");
        }
    }

    private static void printOmnivores(List<Animal> pets) {
        boolean foundOmnivores = false;
        for (Animal pet : pets) {

            if (pet instanceof Omnivore) {
                foundOmnivores = true;
                System.out.println(pet);
            }
        }
        if (!foundOmnivores) {
            System.out.println("No omnivores found.");
        }
    }
}
