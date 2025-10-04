public class AppleMusic extends MusicApp {

    public AppleMusic(MusicPlayer player) {
        super(player);
    }

    @Override
    public void playSong(String song) {
        System.out.println("Apple Music App: ");
        player.play(song);
    }
}