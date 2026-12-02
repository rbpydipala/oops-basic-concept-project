import java.util.ArrayList;

public class GetSetArrayList {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        System.out.println("ArrayList: " + list);

        // Get element at index 1
        String fruit = list.get(1);
        System.out.println("Element at index 1: " + fruit);

        // Set element at index 2
        list.set(2, "Grapes");
        System.out.println("Updated ArrayList: " + list);
    }
}
