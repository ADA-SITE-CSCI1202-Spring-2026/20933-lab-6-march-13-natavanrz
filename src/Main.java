// Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("Creating my first animal...");
        Animal myPet = new Animal("Whiskers", "Me", 5);
        System.out.println(myPet);

        System.out.println("\nCreating another animal with same info...");
        Animal samePet = new Animal("Whiskers", "Me", 5);

        if (myPet.equals(samePet)) {
            System.out.println("They are the same animal");
        } else {
            System.out.println("They are different");
        }

        System.out.println("\nTrying to change age to -1...");
        try {
            myPet.setAge(-1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nNow making a dog...");
        Dog myDog = new Dog("Buddy", "Me", 3, "Golden Retriever");
        System.out.println(myDog);

        Dog sameDog = new Dog("Buddy", "Me", 3, "Golden Retriever");

        if (myDog.equals(sameDog)) {
            System.out.println("Same dog");
        }

        Dog otherDog = new Dog("Max", "You", 1, "Pug");
        System.out.println("Another dog: " + otherDog);



        System.out.println("\nBANK ACCOUNT");

        Account myAccount = new Account(123, "Alex", 500.0);
        System.out.println("I have $" + myAccount.getBalance());

        myAccount.deposit(100.0);
        System.out.println("After deposit: $" + myAccount.getBalance());

        System.out.println("\nTrying to take out $50...");
        try {
            myAccount.withdraw(50.0);
            System.out.println("Took out $50");
            System.out.println("Now I have $" + myAccount.getBalance());
        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nTrying to take out $1000...");
        try {
            myAccount.withdraw(1000.0);
        } catch (InvalidAmountException e) {
            System.out.println("Could not withdraw: " + e.getMessage());
        }

        System.out.println("\nStill have $" + myAccount.getBalance());
        System.out.println("Done");
    }
}