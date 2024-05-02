package ba.smoki;

public class Albums {
    private int id;
    private int musicianId;
    private String title;
    private int releaseYear;
    private String recordLabel;

    public Albums(int id, int musicianId, String title, int releaseYear, String recordLabel) {
        this.id = id;
        this.musicianId = musicianId;
        this.title = title;
        this.releaseYear = releaseYear;
        this.recordLabel = recordLabel;
    }

    public Albums(int musicianId, String title, int releaseYear, String recordLabel) {
        this.musicianId = musicianId;
        this.title = title;
        this.releaseYear = releaseYear;
        this.recordLabel = recordLabel;
    }

    public Albums(String title, int releaseYear, String recordLabel) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.recordLabel = recordLabel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMusicianId() {
        return musicianId;
    }

    public void setMusicianId(int musicianId) {
        this.musicianId = musicianId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getRecordLabel() {
        return recordLabel;
    }

    public void setRecordLabel(String recordLabel) {
        this.recordLabel = recordLabel;
    }

    @Override
    public String toString() {
        return "\n"+title+ ", release year: " +releaseYear+ ", record label: " +recordLabel;
    }
}
