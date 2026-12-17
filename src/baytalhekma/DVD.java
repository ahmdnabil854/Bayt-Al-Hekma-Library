package baytalhekma;

public class DVD extends LibraryItem{
    private final int durationMinutes;

    public DVD(int catalogueId, String title, int durationMinutes) {
        super(catalogueId, title, "DVD", 1.00);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes(){
        return durationMinutes;
    }

    @Override
    public String getExtraDetail(){
        return "Duration: " + getDurationMinutes() + " minutes.";
    }
}