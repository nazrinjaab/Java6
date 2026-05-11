public class MusicPlayer implements Downloadable, Playable{




    @Override
    public void canDownload() {
        System.out.println("download");
    }

    @Override
    public void canPlay() {
        System.out.println("play");
    }
}
