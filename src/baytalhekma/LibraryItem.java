package baytalhekma;

public abstract class LibraryItem {
    private final int catalogueId;
    private final String title;
    private int borrowerId = 0;
    private final String typeName;
    private final double dailyLateFee;
    protected LibraryItem(int catalogueId, String title, String typeName,  double dailyLateFee) {
        this.catalogueId = catalogueId;
        this.title = title;
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public String getTypeName() {
        return typeName;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public boolean borrowBy(int memberId){
        if(memberId <= 0 || borrowerId != 0) return false;

        borrowerId = memberId;
        return true;
    }

    public boolean isAvailable() {
        return (borrowerId == 0);
    }

    public boolean returnBy(int memberId){
        if(memberId <= 0 || borrowerId != memberId) return false;

        borrowerId = 0;
        return true;
    }

    public double calculateLateFee(int daysLate){
        if(daysLate <= 0) return 0.0;
        return dailyLateFee * daysLate;
    }

    public String getSummary() {
        String status = isAvailable() ? "Available" : "Borrowed by: " + borrowerId;
        return "{" + typeName + " | ID: " + catalogueId + ", Title: " + title + " , " + getExtraDetail() + " , " + status + "}";
    }

    public abstract String getExtraDetail();
}