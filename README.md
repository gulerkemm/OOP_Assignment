# Gym Management System — Assignment 1, Variant 3

Course: IT 2611 Object-Oriented Programming (Java)

Student: Gulerkem Mussulmankulova 

Variant: 3

Main entity: GymMember

Container: Gym

## Project Files

1. GymMember.java — member data, validation, unique ID generation and behaviour methods.

2. Gym.java — array-based container for gym members.

3. MembershipType.java — MembershipType and TrainingGoal enums.

4. Main.java — demonstration of the program features.

5. GymMemberTest.java — standalone tests with PASS/FAIL output.

6. README.md — project description and run instructions.

## How to Run

Open the project in IntelliJ IDEA.

Compile all Java files:

javac *.java

Run the main program:

java Main

Run the tests:

java GymMemberTest

## Membership Fees

- BASIC: 5000
- STANDARD: 8000
- PREMIUM: 12000

## Validation

The program checks member names, age, weight, membership type and gym capacity.

Invalid values are rejected with IllegalArgumentException.

## Testing

The test class checks normal, boundary and invalid cases.