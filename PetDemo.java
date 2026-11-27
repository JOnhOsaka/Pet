

public class PetDemo {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Initial (possibly inaccurate) record
        Pet pet = new Pet("Jane Doe", "Unknown", 0);
        pet.setWeight(0.0);

        System.out.println("Current records:");
        System.out.println("Name: " + pet.getName());
        System.out.println("Age: " + pet.getAge());
        System.out.println("Weight: " + pet.getWeight() + " pounds");

        System.out.print("Please enter the correct pet name: ");
        String nameInput = scanner.nextLine().trim();
        if (!nameInput.isEmpty()) {
            pet.setName(nameInput);
        }

        System.out.print("Please enter the correct pet age: ");
        String ageInput = scanner.nextLine().trim();
        if (!ageInput.isEmpty()) {
            try {
                int age = Integer.parseInt(ageInput);
                pet.setAge(age);
            } catch (NumberFormatException ignored) {
            }
        }

        System.out.print("Please enter the correct pet weight: ");
        String weightInput = scanner.nextLine().trim();
        if (!weightInput.isEmpty()) {
            try {
                double w = Double.parseDouble(weightInput);
                pet.setWeight(w);
            } catch (NumberFormatException ignored) {
            }
        }

        System.out.println();
        System.out.println("My updated records now say:");
        System.out.println("Name: " + pet.getName());
        System.out.println("Weight: " + pet.getWeight() + " pounds");

        scanner.close();
    }
}
