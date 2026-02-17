public class Song {
    // Initalized the required variables
    String title;
    String artist;
    double length;

    //Constructor
    public Song(String title, String artist, double length) {
        this.title = title;
        this.artist = artist;
        this.length = length;
    }
    // Returns All info about song
    public String toString(){
    return "Song title:" + title + "Artist Name:" + artist + "Song Length:" + length;
    }
}
