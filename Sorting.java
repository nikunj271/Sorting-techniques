import java.util.ArrayList;
import java.util.List;

public class Sorting {
    public static void main(String[] args) {
        List<String[]> persons = new ArrayList<>();
        persons.add(new String[]{"Anil", "Kumar", "04/04/2000"});
        persons.add(new String[]{"Amit", "Kumar", "04/04/2001"});
        persons.add(new String[]{"Asraf", "Seikh", "08/12/2008"});

        quicksort(persons, 0, persons.size() - 1);

        // Find the position of a specific person (e.g., Asraf Seikh)
        String[] targetPerson = new String[]{"Asraf", "Seikh", "08/12/2008"};
        int position = findPosition(persons, targetPerson) + 1;
        System.out.println("Position of " + targetPerson[0] + " " + targetPerson[1] + " is " + position);
    }

    public static void quicksort(List<String[]> arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quicksort(arr, low, pi - 1);
            quicksort(arr, pi + 1, high);
        }
    }

    public static int partition(List<String[]> arr, int low, int high) {
        String[] pivot = arr.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (comparePersons(arr.get(j), pivot) <= 0) {
                i++;
                String[] temp = arr.get(i);
                arr.set(i, arr.get(j));
                arr.set(j, temp);
            }
        }

        String[] temp = arr.get(i + 1);
        arr.set(i + 1, arr.get(high));
        arr.set(high, temp);

        return i + 1;
    }

    private static int comparePersons(String[] person1, String[] person2) {
        // Priority rule for a person:
        // (i) First letter of firstname
        // (ii) First letter of lastname
        // (iii) Date of birth
        if (person1[0].charAt(0) < person2[0].charAt(0)) {
            return -1;
        } else if (person1[0].charAt(0) > person2[0].charAt(0)) {
            return 1;
        } else if (person1[1].charAt(0) < person2[1].charAt(0)) {
            return -1;
        } else if (person1[1].charAt(0) > person2[1].charAt(0)) {
            return 1;
        } else {
            return person1[2].compareTo(person2[2]);
        }
    }

    public static int findPosition(List<String[]> arr, String[] targetPerson) {
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i)[0].equals(targetPerson[0]) && arr.get(i)[1].equals(targetPerson[1]) && arr.get(i)[2].equals(targetPerson[2])) {
                return i;
            }
        }
        return -1; // Person not found
    }
}

