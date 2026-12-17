package baytalhekma;

public class Teacher extends Member{
    private final String department;

    public Teacher(int membershipId, String name, String department) {
        super(membershipId, name, "Teacher", 5);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getExtraDetail(){
        return " , Department: " + getDepartment();
    }
}