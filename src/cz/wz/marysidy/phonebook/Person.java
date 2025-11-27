package cz.wz.marysidy.phonebook;

import java.util.Objects;

public class Person {
    private String surname;
    private String name;
//    LocalDate birthday;

    public Person(String surname, String name) {
        this.surname = surname;
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(getSurname(), person.getSurname()) && Objects.equals(getName(), person.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getSurname(), getName());
    }

    @Override
    public String toString() {
        return "Person{" + surname + " " + name + '}';
    }
}
