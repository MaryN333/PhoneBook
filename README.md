Java Collections: Phone Book Implementation
Now that we've studied Java Collections, we can create data storage containers 📦

# Task: Phone Book Implementation

Develop a PhoneBook class that models a simple but correctly functioning phone book.

## Data Requirements:

Each entry in the phone book represents a Person with a first name and a last name.

A single person can have multiple phone numbers, but numbers must be unique for that person.

The same phone number cannot belong to different people. An attempt to add an existing number to a different person must be rejected.

The phone book does not allow duplicate persons (i.e., two entries with the same first and last name). If such an attempt is made, the system should treat it as the same person and, if necessary, add new phone numbers to the existing record.

### Required Methods:

- Add a Person

Accepts a first name, a last name, and optionally, one or more phone numbers.

If a person with the same first and last name already exists, the new numbers should be added to the existing record (while maintaining number uniqueness).

- Add a Phone to an Existing Person

Adds a new phone number to an existing person (identified by first and last name), but only if the number is not already used by this or any other person.

- Find a Person by Phone Number

Accepts a phone number and returns the single person to whom it belongs.

It is guaranteed that the number is unique and belongs to only one person.

- Find All Phones by Person

Accepts a first and last name and returns all phone numbers associated with that person (as a Collection or List).