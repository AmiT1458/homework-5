public class Cinema {
    private final int MOVIES_LENGTH = 10;
    private Movie[] movies = new Movie[MOVIES_LENGTH];
    private static int countMovieIndx = 0;

    public boolean addMovie(Movie movie) {
        if (countMovieIndx >= MOVIES_LENGTH - 1 || movie == null) return false;

        movies[countMovieIndx++] = movie;
        System.out.println(movies[countMovieIndx - 1]);
        return true;
    }

    public Movie findMovie(String title) {
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) return movie;
        }

        return null;
    }

    public void printMovies() {
        for (Movie movie : movies) System.out.println(movie);
    }

    public void printMovies(GENRE genre) {
        System.out.println(movies[0]);
        for (Movie movie : movies) if (movie.getGenre().equals(genre)) System.out.println(movie);
    }

    public double getAverageDuration() {
        if (countMovieIndx == 0 || movies == null) return 0;

        int sum = 0;
        for (int i = 0; i < countMovieIndx; i++) sum += movies[i].getDuration();

        return (double)sum / (countMovieIndx);
    }


}
