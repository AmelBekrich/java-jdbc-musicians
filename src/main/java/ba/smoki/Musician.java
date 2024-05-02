package ba.smoki;

public class Musician {
    private int id;
    private String musicianName;
    private String performingType;
    private int foundingYear;
    private int endingYear;
    private String website;

    public Musician() {
    }

    public Musician(String musicianName, String performingType, int foundingYear, int endingYear, String website) {
        this.musicianName = musicianName;
        this.performingType = performingType;
        this.foundingYear = foundingYear;
        this.endingYear = endingYear;
        this.website = website;
    }

    public Musician(String musicianName, String performingType, int foundingYear) {
        this.musicianName = musicianName;
        this.performingType = performingType;
        this.foundingYear = foundingYear;
    }

    public Musician(String musicianName, String performingType, int foundingYear, int endingYear) {
        this.musicianName = musicianName;
        this.performingType = performingType;
        this.foundingYear = foundingYear;
        this.endingYear = endingYear;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMusicianName() {
        return musicianName;
    }

    public void setMusicianName(String musicianName) {
        this.musicianName = musicianName;
    }

    public String getPerformingType() {
        return performingType;
    }

    public void setPerformingType(String performingType) {
        this.performingType = performingType;
    }

    public int getFoundingYear() {
        return foundingYear;
    }

    public void setFoundingYear(int foundingYear) {
        this.foundingYear = foundingYear;
    }

    public int getEndingYear() {
        return endingYear;
    }

    public void setEndingYear(int endingYear) {
        this.endingYear = endingYear;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    @Override
    public String toString() {
        if (getEndingYear() == 0) {
            return musicianName + ", " +performingType+ ", " +foundingYear+ " - (active), website: " +website;
        } else
        return musicianName + ", " +performingType+ ", " +foundingYear+ " - " +endingYear+ ", website: " +website;
    }
}
