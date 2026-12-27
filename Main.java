public class Main {
    public static void main(String[] args) {
        System.out.println("===== GYM MANAGEMENT SYSTEM =====");

        Gym gym = new Gym(4);

        GymMember member1 = new GymMember(
                "Aruzhan", 19, 52.5,
                MembershipType.PREMIUM,
                TrainingGoal.GENERAL_FITNESS);

        GymMember member2 = new GymMember("Dias", 20);

        GymMember member3 = new GymMember(
                "Amina", 22, 61.0,
                MembershipType.STANDARD,
                TrainingGoal.MUSCLE_GAIN);

        System.out.println("\n--- Adding members ---");
        System.out.println("Aruzhan added: " + gym.addMember(member1));
        System.out.println("Dias added: " + gym.addMember(member2));
        System.out.println("Amina added: " + gym.addMember(member3));

        System.out.println("\n--- All members ---");
        gym.printAllMembers();

        System.out.println("\n--- Getters and setters ---");
        System.out.println("Member name: " + member1.getName());
        System.out.println("Member age: " + member1.getAge());

        member2.setWeight(68.5);
        member2.setTrainingGoal(TrainingGoal.WEIGHT_LOSS);

        System.out.println("Updated Dias: " + member2);

        System.out.println("\n--- Member behaviour ---");
        System.out.println("Aruzhan check-in: " + member1.checkIn());
        System.out.println("Aruzhan visits: " + member1.getVisits());

        System.out.println("Aruzhan monthly fee: "
                + member1.calculateMonthlyFee());

        member2.cancelMembership();

        System.out.println("Dias check-in after cancellation: "
                + member2.checkIn());

        member2.renewMembership();

        System.out.println("Dias check-in after renewal: "
                + member2.checkIn());

        System.out.println("\n--- Search ---");
        System.out.println("Find Amina by ID: "
                + gym.findMemberById(member3.getId()));

        System.out.println("Search unknown ID: "
                + gym.findMemberById(999));

        System.out.println("\n--- Statistics and filter ---");
        System.out.println("Average age: " + gym.averageAge());

        System.out.println("Active members: "
                + gym.countActiveMembers());

        System.out.println("Members with BASIC membership:");
        gym.printMembersByType(MembershipType.BASIC);

        System.out.println("\n--- Remove by ID ---");
        System.out.println("Amina removed: "
                + gym.removeMemberById(member3.getId()));

        System.out.println("Remove unknown ID: "
                + gym.removeMemberById(999));

        System.out.println("Members after removal:");
        gym.printAllMembers();

        System.out.println("\n--- Container status ---");
        System.out.println("Size: " + gym.getSize());
        System.out.println("Capacity: " + gym.getCapacity());
        System.out.println("Is empty: " + gym.isEmpty());
        System.out.println("Is full: " + gym.isFull());

        System.out.println("\n--- Invalid input validation ---");

        try {
            new GymMember("Invalid", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid age: "
                    + e.getMessage());
        }

        try {
            new Gym(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid capacity: "
                    + e.getMessage());
        }

        System.out.println("\n===== PROGRAM FINISHED =====");
    }
}