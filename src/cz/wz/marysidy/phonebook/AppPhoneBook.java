package cz.wz.marysidy.phonebook;

import java.util.Map;
import java.util.Set;

public class AppPhoneBook {
    public static void main(String[] args) {
        Code czech = new Code("+420", null, "Czech republic", null);
        Code rus = new Code("+7", "495", "Russia", "Moscow");

        PhoneNumber maryN = new PhoneNumber(czech, "777777777");
        PhoneNumber pabloN = new PhoneNumber(rus, "5555555");
        PhoneNumber petraN1 = new PhoneNumber(new Code("+49", null, "Germany", null), "752364");
        PhoneNumber petraN2 = new PhoneNumber(rus, "757555555");

        PhoneBook phoneBook = new PhoneBook();
        // UnsupportedOperationException, can`t use 'put'
//        phoneBook.getPhoneBook().put(new Person("Sid", "Mary"), Set.of(maryN));


        phoneBook.addPerson("Sidy", "Mary");
        phoneBook.addPerson("Sidy", "Mary", maryN);
        phoneBook.addPhoneNumber("Escobar", "Pablo", maryN);
        phoneBook.addPerson("Escobar", "Pablo", maryN, pabloN);
        phoneBook.addPerson("Petrova", "Petra", petraN1, petraN2);

        System.out.println("Method findPersonByNumber(petraN1): " + phoneBook.findPersonByNumber(petraN1));
        System.out.println("Method findNumbersByPerson(\"Petrova\", \"Petra\"): " + phoneBook.findNumbersByPerson("Petrova", "Petra"));

        printPhoneBook(phoneBook);

    }

    public static void printPhoneBook(PhoneBook phoneBook) {
        System.out.println("-*".repeat(25));
        for (Map.Entry<Person, Set<PhoneNumber>> entry : phoneBook.getPhoneBook().entrySet()) {
            System.out.println(entry);
        }
    }
}
