
class StaffMember {

    String role() {
        return "Staff member";
    }
}

class Teacher extends StaffMember {

    @Override
    String role() {
        return "Teacher";
    }
}

class Coach extends StaffMember {

    @Override
    String role() {
        return "Coach";
    }
}

class Librarian extends StaffMember {

    @Override
    String role() {
        return "Librarian";
    }
}

public class PolymorphicArray {

    public static void main(String[] args) {

        StaffMember[] staff = {new Teacher(), new Coach(), new Librarian(),new StaffMember(),new StaffMember(),new StaffMember()};
        for (StaffMember member : staff) {
            System.out.println(member.role());
        }
    }
}
