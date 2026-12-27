public class Gym {
    private final GymMember[] members;
    private int size;

    public Gym(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be positive.");
        }
        members = new GymMember[capacity];
        size = 0;
    }

    public boolean addMember(GymMember member) {
        if (member == null || size == members.length) {
            return false;
        }

        if (findMemberById(member.getId()) != null) {
            return false;
        }

        members[size] = member;
        size++;
        return true;
    }

    public boolean removeMemberById(int id) {
        int index = indexOf(id);

        if (index == -1) {
            return false;
        }

        for (int i = index; i < size - 1; i++) {
            members[i] = members[i + 1];
        }

        members[size - 1] = null;
        size--;
        return true;
    }

    public GymMember findMemberById(int id) {
        int index = indexOf(id);
        return index == -1 ? null : members[index];
    }

    private int indexOf(int id) {
        for (int i = 0; i < size; i++) {
            if (members[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public void printAllMembers() {
        if (size == 0) {
            System.out.println("The gym has no members.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(members[i]);
        }
    }

    public double averageAge() {
        if (size == 0) {
            return 0.0;
        }

        int totalAge = 0;

        for (int i = 0; i < size; i++) {
            totalAge += members[i].getAge();
        }

        return (double) totalAge / size;
    }

    public int countActiveMembers() {
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (members[i].isActive()) {
                count++;
            }
        }

        return count;
    }

    public void printMembersByType(MembershipType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                    "Membership type cannot be null.");
        }

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (members[i].getMembershipType() == type) {
                System.out.println(members[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No members with " + type + " membership.");
        }
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return members.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == members.length;
    }
}