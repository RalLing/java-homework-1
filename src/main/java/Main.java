import java.util.*;

public class Main {

    public static class PhoneBook {
        private final Map<String, List<String>> contacts = new HashMap<>();

        public void add(String surname, String phoneNumber) {
            contacts.computeIfAbsent(surname, k -> new ArrayList<>()).add(phoneNumber);
        }

        public List<String> get(String surname) {
            return contacts.getOrDefault(surname, Collections.emptyList());
        }
    }

    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "+375 (29) 111-22-33");
        phoneBook.add("Петров", "+375 (33) 444-55-66");
        phoneBook.add("Иванов", "+375 (44) 777-88-99");//Однофамилец наверно
        phoneBook.add("Сидоров", "+375 (25) 000-11-22");
        phoneBook.add("Иванов", "+375 (29) 999-00-11");

        System.out.println("Телефоны по фамилии Иванов: " + phoneBook.get("Иванов"));
        System.out.println("Телефоны по фамилии Петров: " + phoneBook.get("Петров"));
        System.out.println("Телефоны по фамилии Козлов (нет в базе): " + phoneBook.get("Козлов"));
    }
}
