package baytalhekma;

public class Magazine extends LibraryItem{
    private final int issueNumber;

    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title, "Magazine", 0.25);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }
    @Override
    public String getExtraDetail(){
        return "Issue Number: " + getIssueNumber();
    }
}