public abstract class MusicApp {
    protected MusicPlayer player;

    public MusicApp(MusicPlayer player) {
        this.player = player;
    }

    public abstract void playSong(String song);
}
