// Represents a single memory stored by the assistant
public class Memory {

    // Encapsulation: data is kept private
    private String information;
    private String category;

    // Constructor
    public Memory(String information, String category) {
        this.information = information;
        this.category = category;
    }

    // Getter methods provide controlled access to private data
    public String getInformation() {
        return information;
    }

    public String getCategory() {
        return category;
    }

    // Method overriding: provides a custom string representation of the object
    @Override
    public String toString() {
        return category + " : " + information;
    }
}