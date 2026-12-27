public class GymMemberTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("===== GYM MEMBER TESTS =====");

        // Normal cases
        GymMember member = new GymMember(
                "Test User", 20, 65.0,
                MembershipType.STANDARD,
                TrainingGoal.MUSCLE_GAIN);

        check("Normal: member name is saved",
                member.getName().equals("Test User"));

        check("Normal: monthly fee for STANDARD is 8000",
                member.calculateMonthlyFee() == 8000.0);

        check("Normal: active member can check in",
                member.checkIn() && member.getVisits() == 1);

        check("Normal: member can be found in gym",
                findTest());

        // Boundary cases
        GymMember minimumAgeMember =
                new GymMember("Minimum Age", 14);

        check("Boundary: minimum allowed age 14 is accepted",
                minimumAgeMember.getAge() == 14);

        Gym gym = new Gym(1);

        check("Boundary: first member fits in capacity-one gym",
                gym.addMember(member));

        check("Boundary: full gym rejects another member",
                !gym.addMember(minimumAgeMember));

        check("Boundary: removing the only member makes gym empty",
                gym.removeMemberById(member.getId()) && gym.isEmpty());

        // Invalid cases
        check("Invalid: age below 14 is rejected",
                rejectsInvalidAge());

        check("Invalid: empty name is rejected",
                rejectsEmptyName());

        check("Invalid: zero capacity is rejected",
                rejectsZeroCapacity());

        System.out.println("------------------------------");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }

    private static boolean findTest() {
        Gym gym = new Gym(2);

        GymMember member =
                new GymMember("Search User", 21);

        gym.addMember(member);

        return gym.findMemberById(member.getId()) == member;
    }

    private static boolean rejectsInvalidAge() {
        try {
            new GymMember("Wrong Age", 13);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    private static boolean rejectsEmptyName() {
        try {
            new GymMember("   ", 20);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    private static boolean rejectsZeroCapacity() {
        try {
            new Gym(0);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }
}