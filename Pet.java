public class Pet {
    private String name;
    private String species;
    private int age;
    private double weight;

    // Constructor: initialize all fields (name, species, age)
    // Constructor: initialize all fields (name, species, age)
    public Pet(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.weight = 0.0;
    }

    // Constructor: two-argument constructor, defaults age to 0
    public Pet(String name, String species) {
        this(name, species, 0);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Pet{name='" + name + "', species='" + species + "', age=" + age + ", weight=" + weight + "}";
    }

    public void speak() {
        System.out.println(name + " the " + species + " says: Hello!");
    }
}
