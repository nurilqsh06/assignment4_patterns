public class Client {
    public static void main(String[] args) {
        MusicApp spotifyMP3 = new Spotify(new MP3Player());
        spotifyMP3.playSong("Wildflower");

        MusicApp appleMusicCD = new AppleMusic(new CDPlayer());
        appleMusicCD.playSong("Daylight");
    }
}
