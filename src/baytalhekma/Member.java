package baytalhekma;

public abstract class Member {
    private final int membershipId;
    private final String name;
    private final String typeName;
    private final int borrowingLimit;
    private int numberOfItemsCurrentlyHeld = 0;

    protected Member(int membershipId, String name, String typeName, int borrowingLimit) {
        this.membershipId = membershipId;
        this.name = name;
        this.typeName = typeName;
        this.borrowingLimit = borrowingLimit;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfItemsCurrentlyHeld() {
        return numberOfItemsCurrentlyHeld;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public boolean canBorrow(){
        return numberOfItemsCurrentlyHeld < borrowingLimit;
    }

    public void addBorrowed(){
        numberOfItemsCurrentlyHeld++;
    }

    public void removeBorrowed(){
        if(numberOfItemsCurrentlyHeld > 0)
            numberOfItemsCurrentlyHeld--;
    }

    public String getSummary(){

        return "{" + getTypeName() + " | ID: " +  getMembershipId() + " , Name: " +  getName() + getExtraDetail() + " , Held: " + getNumberOfItemsCurrentlyHeld() + "/"  + getBorrowingLimit() + "}";
    }

    public String getExtraDetail(){
        return "";
    }
}