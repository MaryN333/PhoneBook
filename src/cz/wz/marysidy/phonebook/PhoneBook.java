package cz.wz.marysidy.phonebook;

import java.util.*;

public class PhoneBook {
    private final Map<Person, Set<PhoneNumber>> phoneBook = new HashMap<>();

    public Map<Person, Set<PhoneNumber>> getPhoneBook() {
        return Collections.unmodifiableMap(phoneBook);
    }

    public boolean addPerson(String surname, String name, PhoneNumber... phoneNumbers) {
        Person person = new Person(surname, name);

        if (!phoneBook.containsKey(person)) {
            Set<PhoneNumber> numbers = new HashSet<>();

            for (PhoneNumber number : phoneNumbers) {
                if (!isNumberUsed(number)) {
                    numbers.add(number);
                }
            }

            phoneBook.put(person, numbers);
            System.out.printf("%s %s and phone numbers %s have been added.%n", person.getSurname(), person.getName(), numbers);
            return true;
        }

        if (phoneNumbers.length > 0) {
            for (PhoneNumber number : phoneNumbers) {
                addPhoneNumber(surname, name, number);
            }
            return true;
        }
        return false;
    }

    public boolean addPhoneNumber(String surname, String name, PhoneNumber phoneNumber) {
        Person person = new Person(surname, name);

        if (!phoneBook.containsKey(person)) {
            return addPerson(surname, name, phoneNumber);
        }

        Set<PhoneNumber> existingNumbers = phoneBook.get(person);
        if (!isNumberUsed(phoneNumber)) {
            existingNumbers.add(phoneNumber);
            return true;
        }
        return false;
    }

    private boolean isNumberUsed(PhoneNumber phoneNumber) {
        for (Set<PhoneNumber> numbers : phoneBook.values()) {
            if (numbers.contains(phoneNumber)) {
                return true;
            }
        }
        return false;
    }

    public Person findPersonByNumber(PhoneNumber phoneNumber) {
        for (Map.Entry<Person, Set<PhoneNumber>> entry : phoneBook.entrySet()) {
            if (entry.getValue().contains(phoneNumber)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public Set<PhoneNumber> findNumbersByPerson(String surname, String name) {
        Person person = new Person(surname, name);
        for (Map.Entry<Person, Set<PhoneNumber>> entry : phoneBook.entrySet()) {
            if (entry.getKey().equals(person)) {
                return entry.getValue();
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "phoneBook=" + phoneBook + '}';
    }
}
