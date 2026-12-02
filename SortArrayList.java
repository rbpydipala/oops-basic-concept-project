import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortArrayList {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        list.add("Banana");
        list.add("Apple");
        list.add("Orange");
        list.add("Grapes");
        Collections.sort(list);
        System.out.println("Sorted ArrayList: " + list);
        for(String fruit : list){
            System.out.println(fruit);
        }

        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(2);
        numbers.add(8);
        numbers.add(1);
        Collections.sort(numbers);
        System.out.println("Sorted ArrayList of numbers: " + numbers);
        for (Integer number : numbers){
            System.out.println(number);
        }
    }
}
