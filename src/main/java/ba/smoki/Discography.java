package ba.smoki;

import java.util.List;

public class Discography {
    private Artist artist;
    private List<Albums> albumsList;

    public Discography(Artist artist, List<Albums> albumsList) {
        this.artist = artist;
        this.albumsList = albumsList;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public List<Albums> getAlbumsList() {
        return albumsList;
    }

    public void setAlbumsList(List<Albums> albumsList) {
        this.albumsList = albumsList;
    }

    public void display() {
        System.out.println(artist.getMusicianName()+ ", " + artist.getPerformingType()+ ", " +"Albums: " +getAlbumsList().toString());

    }

    @Override
    public String toString() {
        return artist+ ", " +albumsList;
    }
}
