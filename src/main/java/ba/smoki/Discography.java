package ba.smoki;

import java.util.List;

public class Discography {
    private Musician musician;
    private List<Albums> albumsList;

    public Discography(Musician musician, List<Albums> albumsList) {
        this.musician = musician;
        this.albumsList = albumsList;
    }

    public Musician getMusician() {
        return musician;
    }

    public void setArtist(Musician musician) {
        this.musician = musician;
    }

    public List<Albums> getAlbumsList() {
        return albumsList;
    }

    public void setAlbumsList(List<Albums> albumsList) {
        this.albumsList = albumsList;
    }

    public void display() {
        System.out.println("\n" +musician.getMusicianName()+ ", " + musician.getPerformingType()+ ", " +"Albums: " +getAlbumsList().toString());
    }

    @Override
    public String toString() {
        return musician+ ", " +albumsList;
    }
}
