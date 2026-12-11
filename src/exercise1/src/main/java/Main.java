import Animal.Animal;
import Animal.Dog;
import Animal.Cat;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int countPets;

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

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

            outputPets(pets);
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

    private static double inputMass(Scanner scanner) {
        double number = 0.0;

        boolean checkInput = false;

        do {
            try {
                number = scanner.nextDouble();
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

        System.out.print("Input pet type (dog/cat): ");
        petType = scanner.nextLine().trim().toLowerCase();

        if (!petType.equals("dog") && !petType.equals("cat")) {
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

        System.out.print("Input pet mass: ");
        double petMass = inputMass(scanner);

        if (petMass <= 0) {
            System.out.println("Incorrect input. Mass <= 0");
            return null;
        }

        if (petType.equals("cat")) {
            return new Cat(petName, petAge, petMass);
        } else {
            return new Dog(petName, petAge, petMass);
        }
    }


    static void outputPets(List<Animal> pets) {
        if (pets.isEmpty()) {
            System.out.println("No pets were entered.");
            return;
        }

        for (Animal pet : pets) {
            System.out.println(pet);
        }
    }
}
