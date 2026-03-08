package ba.smoki;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost/musicians", "root", "rootroot")) {
            if (!connection.isClosed()) {
                System.out.println("Connection SUCCESSFUL");
            } else {
                System.out.println("Connection FAILED");
            }

            Musician maddona = new Musician("Madonna", "solo", 1982);
            Musician mickJagger = new Musician("Mick Jagger", "band", 1962);
            Musician johnLennon = new Musician("John Lennon", "solo", 1940, 1980);
            Musician elvisPresley = new Musician("Elvis Presley", "solo", 1954);

            String SQLInsert = "INSERT INTO musician (musician_name, performing_type, founding_year, ending_year) VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(SQLInsert);

            // Inserting musicians
//            insertMusician(connection, maddona);
//            insertMusician(connection, mickJagger);
//            insertMusician(connection, johnLennon);
//            insertMusician(connection, elvisPresley);

            Musician m5 = new Musician("Ringo Starr", "band", 1960, 1970);
//            insertMusician(connection, m5);

            Statement statement = connection.createStatement();
//            statement.execute("UPDATE musician set ending_year=1977 where id=4");
//            statement.execute("DELETE FROM musician where id=5");

            /**  Musicians from ResultSet   **/
            List<Musician> musicianList = new ArrayList<>();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM musician");
            while (resultSet.next()) {
                Musician musician = new Musician(resultSet.getString("musician_name"),
                        resultSet.getString("performing_type"),
                        resultSet.getInt("founding_year"),
                        resultSet.getInt("ending_year"),
                        resultSet.getString("official_website"));
                musicianList.add(musician);
            }

            for (Musician musicians: musicianList) {
                System.out.println(musicians);
            }

            // Change the year filter
            int givenYear = 1960;

            System.out.println("\nMusicians formed after the year " +givenYear+ " are: ");
            ResultSet givenYearResultSet = statement.executeQuery("SELECT * FROM musician WHERE founding_year >= 1960");
            while (givenYearResultSet.next()) {
                System.out.println(givenYearResultSet.getString("musician_name") + ", " + givenYearResultSet.getString("founding_year"));
            }

            System.out.println("\nSolo Musicians: ");
            ResultSet soloMusicianResultSet = statement.executeQuery("SELECT * FROM musician WHERE performing_type = 'solo'");
            while (soloMusicianResultSet.next()) {
                System.out.println(soloMusicianResultSet.getString("musician_name"));
            }


            /**  Musicians loaded from Artist class   **/
            List<Musician> artistList = new ArrayList<>();
            ResultSet artistResultSet = statement.executeQuery("SELECT * FROM musician");
            while (artistResultSet.next()) {
                Musician musician;
                String name = artistResultSet.getString("musician_name");
                String performingType = artistResultSet.getString("performing_type");
                int foundingYear = artistResultSet.getInt("founding_year");
                int endingYear = artistResultSet.getInt("ending_year");
                String website = artistResultSet.getString("official_website");

                musician = new Musician(name, performingType, foundingYear, endingYear, website);
                artistList.add(musician);
            }

            System.out.println("\n\nMusicians from Artist class: ");
            for (Musician artists: artistList) {
                System.out.println(artists);
            }

            System.out.println("\nSolo musicians from Artist class: ");
            for (Musician soloArtists: artistList) {
                if (soloArtists.getPerformingType().equals("solo")) {
                    System.out.println(soloArtists.getMusicianName());
                }
            }

            System.out.println("\nMusicians formed after the year " +givenYear+ " from Artist class are: ");
            for (Musician artistsAfterGivenYear: artistList) {
                if (artistsAfterGivenYear.getFoundingYear() >= givenYear) {
                    System.out.println(artistsAfterGivenYear.getMusicianName()+ ", " +artistsAfterGivenYear.getFoundingYear());
                }
            }

            /**  Adding albums for musicians     **/
            int idJohnLennon;
            PreparedStatement albumsPreparedStatement = connection.prepareStatement("SELECT id FROM musician WHERE musician_name = ?");
            albumsPreparedStatement.setString(1, "John Lennon");
            ResultSet insertResultSet = albumsPreparedStatement.executeQuery();
            if (insertResultSet.next()) {
                idJohnLennon = insertResultSet.getInt("id");
            } else {
                throw new SQLException("NOT FOUND");
            }

            PreparedStatement insertPreparedStatement = connection.prepareStatement("INSERT INTO albums (musician_id, title, release_year, record_label) VALUES (?, ?, ?, ?)");
            insertPreparedStatement.setInt(1, idJohnLennon);
            insertPreparedStatement.setString(2, "Double Fantasy");
            insertPreparedStatement.setInt(3, 1980);
            insertPreparedStatement.setString(4, "Apple Records");
//            insertPreparedStatement.execute();

            insertPreparedStatement.setInt(1, idJohnLennon);
            insertPreparedStatement.setString(2, "Imagine");
            insertPreparedStatement.setInt(3, 1971);
            insertPreparedStatement.setString(4, "Apple Records");
//            insertPreparedStatement.execute();

            int idMadonna;
            PreparedStatement madonnaPreparedStatement = connection.prepareStatement("SELECT id FROM musician WHERE musician_name = ?");
            madonnaPreparedStatement.setString(1, "Madonna");
            ResultSet madonnaResultSet = madonnaPreparedStatement.executeQuery();
            if (madonnaResultSet.next()) {
                idMadonna = madonnaResultSet.getInt("id");
            } else {
                throw new SQLException("NOT FOUND");
            }
            insertPreparedStatement.setInt(1, idMadonna);
            insertPreparedStatement.setString(2, "Like a Prayer");
            insertPreparedStatement.setInt(3, 1989);
            insertPreparedStatement.setString(4, "Sire Records");
//            insertPreparedStatement.execute();
            insertPreparedStatement.setInt(1, idMadonna);
            insertPreparedStatement.setString(2, "True Blue");
            insertPreparedStatement.setInt(3, 1986);
            insertPreparedStatement.setString(4, "Sire Records");
//            insertPreparedStatement.execute();


            int idElvisPresley;
            PreparedStatement elvisPreparedStatement = connection.prepareStatement("SELECT id FROM musician WHERE musician_name = ?");
            elvisPreparedStatement.setString(1, "Elvis Presley");
            ResultSet elvisResultSet = elvisPreparedStatement.executeQuery();
            if (elvisResultSet.next()) {
                idElvisPresley = elvisResultSet.getInt("id");
            } else {
                throw new SQLException("NOT FOUND");
            }
            insertPreparedStatement.setInt(1, idElvisPresley);
            insertPreparedStatement.setString(2, "Elvis Presley");
            insertPreparedStatement.setInt(3, 1956);
            insertPreparedStatement.setString(4, "RCA Victors");
//            insertPreparedStatement.execute();
            insertPreparedStatement.setInt(1, idElvisPresley);
            insertPreparedStatement.setString(2, "Blue Hawaii");
            insertPreparedStatement.setInt(3, 1961);
            insertPreparedStatement.setString(4, "RCA Victors");
//            insertPreparedStatement.execute();

            int idMickJagger;
            PreparedStatement mickPreparedStatement = connection.prepareStatement("SELECT id FROM musician WHERE musician_name = ?");
            mickPreparedStatement.setString(1, "Mick Jagger");
            ResultSet mickResultSet = mickPreparedStatement.executeQuery();
            if (mickResultSet.next()) {
                idMickJagger = mickResultSet.getInt("id");
            } else {
                throw new SQLException("NOT FOUND");
            }
            insertPreparedStatement.setInt(1, idMickJagger);
            insertPreparedStatement.setString(2, "Primitive Cool");
            insertPreparedStatement.setInt(3, 1987);
            insertPreparedStatement.setString(4, "Columbia");
//            insertPreparedStatement.execute();
            insertPreparedStatement.setInt(1, idMickJagger);
            insertPreparedStatement.setString(2, "Wandering Spirit");
            insertPreparedStatement.setInt(3, 1993);
            insertPreparedStatement.setString(4, "Atlantic");
//            insertPreparedStatement.execute();


//            statement.execute("DELETE FROM albums WHERE id=5");
//            statement.execute("UPDATE albums SET record_label = 'Geffen Records' WHERE id = 1");

            PreparedStatement albumsStatement = connection.prepareStatement("SELECT * FROM albums WHERE musician_id=1");
            ResultSet albumsResultSet = albumsStatement.executeQuery();
            List<Albums> johnLennonAlbums = new ArrayList<>();
            while (albumsResultSet.next()) {
                String title = albumsResultSet.getString("title");
                int releaseYear = albumsResultSet.getInt("release_year");
                String recordLabel = albumsResultSet.getString("record_label");

                Albums album = new Albums(title, releaseYear, recordLabel);
                johnLennonAlbums.add(album);
            }
            PreparedStatement madonnaAlbumsStatement = connection.prepareStatement("SELECT * FROM albums WHERE musician_id=2");
            ResultSet madonnaResSet = madonnaAlbumsStatement.executeQuery();
            List<Albums> madonnaAlbums = new ArrayList<>();
            while (madonnaResSet.next()) {
                String title = madonnaResSet.getString("title");
                int releaseYear = madonnaResSet.getInt("release_year");
                String recordLabel = madonnaResSet.getString("record_label");

                Albums album = new Albums(title, releaseYear, recordLabel);
                madonnaAlbums.add(album);
            }
            PreparedStatement mickAlbumsStatement = connection.prepareStatement("SELECT * FROM albums WHERE musician_id=3");
            ResultSet mickResSet = mickAlbumsStatement.executeQuery();
            List<Albums> mickAlbums = new ArrayList<>();
            while (mickResSet.next()) {
                String title = mickResSet.getString("title");
                int releaseYear = mickResSet.getInt("release_year");
                String recordLabel = mickResSet.getString("record_label");

                Albums album = new Albums(title, releaseYear, recordLabel);
                mickAlbums.add(album);
            }
            PreparedStatement elvisAlbumsStatement = connection.prepareStatement("SELECT * FROM albums WHERE musician_id=4");
            ResultSet elvisResSet = elvisAlbumsStatement.executeQuery();
            List<Albums> elvisAlbums = new ArrayList<>();
            while (elvisResSet.next()) {
                String title = elvisResSet.getString("title");
                int releaseYear = elvisResSet.getInt("release_year");
                String recordLabel = elvisResSet.getString("record_label");

                Albums album = new Albums(title, releaseYear, recordLabel);
                elvisAlbums.add(album);
            }

            Discography johnLennonDiscography = new Discography(johnLennon, johnLennonAlbums);
            Discography madonnaDiscography = new Discography(maddona, madonnaAlbums);
            Discography mJaggerDiscography = new Discography(mickJagger, mickAlbums);
            Discography ePresleyDiscography = new Discography(elvisPresley, elvisAlbums);
            johnLennonDiscography.display();
            madonnaDiscography.display();
            mJaggerDiscography.display();
            ePresleyDiscography.display();

            System.out.println("\nSearch by a record label:");
            PreparedStatement queryStatement = connection.prepareStatement(
                    "SELECT a.title, a.release_year, a.record_label, m.musician_name, m.performing_type " +
                        "FROM albums a " +
                        "JOIN musician m ON a.musician_id = m.id " +
                        "WHERE a.record_label = ? ");

            queryStatement.setString(1, "RCA Victors");
            ResultSet queryResultSet = queryStatement.executeQuery();
            while (queryResultSet.next()) {
                String musicianName = queryResultSet.getString("musician_name");
                String performingType = queryResultSet.getString("performing_type");
                String albumTitle = queryResultSet.getString("title");
                int releaseYear = queryResultSet.getInt("release_year");
                String recordLabel = queryResultSet.getString("record_label");

                System.out.println("Musician: " +musicianName+
                        "; Performing: " +performingType+
                        "; Album: " +albumTitle+
                        "; Released: " +releaseYear+
                        "; Record Label: " +recordLabel);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void insertMusician(Connection connection, Musician musician) throws SQLException {
        String SQLInsert = "INSERT INTO musician (musician_name, performing_type, founding_year, ending_year) VALUES (?, ?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(SQLInsert);
        preparedStatement.setString(1, musician.getMusicianName());
        preparedStatement.setString(2, musician.getPerformingType());
        preparedStatement.setString(3, String.valueOf(musician.getFoundingYear()));
        preparedStatement.setString(4, String.valueOf(musician.getEndingYear()));
        preparedStatement.execute();
    }
}