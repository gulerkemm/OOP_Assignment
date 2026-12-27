public class GymMember {
    private static int nextId = 1;

    private final int id;
    private String name;
    private int age;
    private double weight;
    private boolean active;
    private MembershipType membershipType;
    private TrainingGoal trainingGoal;
    private int visits;

    public GymMember(String name, int age, double weight,
                     MembershipType membershipType, TrainingGoal trainingGoal) {
        this.id = nextId++;
        setName(name);
        setAge(age);
        setWeight(weight);
        setMembershipType(membershipType);
        setTrainingGoal(trainingGoal);
        this.active = true;
        this.visits = 0;
    }

    public GymMember(String name, int age) {
        this(name, age, 60.0, MembershipType.BASIC,
                TrainingGoal.GENERAL_FITNESS);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isActive() {
        return active;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public TrainingGoal getTrainingGoal() {
        return trainingGoal;
    }

    public int getVisits() {
        return visits;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setAge(int age) {
        if (age < 14 || age > 100) {
            throw new IllegalArgumentException(
                    "Age must be between 14 and 100.");
        }
        this.age = age;
    }

    public void setWeight(double weight) {
        if (weight <= 0 || weight > 300) {
            throw new IllegalArgumentException(
                    "Weight must be greater than 0 and at most 300 kg.");
        }
        this.weight = weight;
    }

    public void setMembershipType(MembershipType membershipType) {
        if (membershipType == null) {
            throw new IllegalArgumentException(
                    "Membership type cannot be null.");
        }
        this.membershipType = membershipType;
    }

    public void setTrainingGoal(TrainingGoal trainingGoal) {
        if (trainingGoal == null) {
            throw new IllegalArgumentException(
                    "Training goal cannot be null.");
        }
        this.trainingGoal = trainingGoal;
    }

    public boolean checkIn() {
        if (!active) {
            return false;
        }
        visits++;
        return true;
    }

    public void renewMembership() {
        active = true;
    }

    public double calculateMonthlyFee() {
        switch (membershipType) {
            case BASIC:
                return 5000.0;
            case STANDARD:
                return 8000.0;
            case PREMIUM:
                return 12000.0;
            default:
                throw new IllegalStateException(
                        "Unknown membership type.");
        }
    }

    public void cancelMembership() {
        active = false;
    }

    @Override
    public String toString() {
        return "GymMember{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", active=" + active +
                ", membershipType=" + membershipType +
                ", trainingGoal=" + trainingGoal +
                ", visits=" + visits +
                '}';
    }
}