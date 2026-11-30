public class Movie {
    private final int id;
    private int duration = 90;
    private String title;

    private GENRE genre = GENRE.UNKNOWN;

    private static int idCounter = 0;

    public Movie(String title, int duration, GENRE genre) {
        this.id = ++idCounter;
        this.duration = duration;
        this.title = title;
        this.genre = genre;

    }

    public Movie(String title, int duration) {
        this.id = ++idCounter;
        setDuration(duration);
        this.title = title;
    }


    public void setDuration(int duration) {
        if (duration > 0) this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public String getTitle() {
        return title;
    }

    public GENRE getGenre() {
        return genre;
    }

    public String toString() {
        return "id: " + id + " title: " + title + " duration: " + duration + " genre: " + genre;
    }


}
