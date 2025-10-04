public class Spotify extends MusicApp {

    public Spotify(MusicPlayer player) {
        super(player);
    }

    @Override
    public void playSong(String song) {
        System.out.println("Spotify App: ");
        player.play(song);
    }
}