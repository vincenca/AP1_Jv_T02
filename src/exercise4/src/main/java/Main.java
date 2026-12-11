import Animal.Animal;
import Animal.Dog;
import Animal.Cat;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        long baseTime = System.currentTimeMillis();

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

            ExecutorService executor = Executors.newFixedThreadPool(pets.size());
            List<Future<String>> futures = new ArrayList<>();

            for (Animal pet : pets) {
                futures.add(executor.submit(() -> {
                    long startTimeMillis = System.currentTimeMillis() - baseTime;
                    double walkTime = pet.goToWalk();

                    try {
                        TimeUnit.SECONDS.sleep((long) walkTime);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    long endTimeMillis = System.currentTimeMillis() - baseTime;

                    double startTime = startTimeMillis / 1000.0;
                    double endTime = endTimeMillis / 1000.0;

                    return String.format("%s, start time = %.2f, end time = %.2f",
                            pet, startTime, endTime);
                }));
            }

            futures.forEach(f -> {
                try {
                    System.out.println(f.get());
                } catch (InterruptedException | ExecutionException e) {
                    e.printStackTrace();
                }
            });

            executor.shutdown();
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

        if (petType.equals("cat")) {
            return new Cat(petName, petAge);
        } else {
            return new Dog(petName, petAge);
        }
    }
}
