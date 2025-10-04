public class CDPlayer implements MusicPlayer {
    @Override
    public void play(String song) {
        System.out.println("Playing " + song + " on CD Player");
    }
}
