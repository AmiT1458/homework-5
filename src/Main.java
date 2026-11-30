import java.lang.management.MonitorInfo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();
        Movie movie1 = new Movie("Or is straight", 180, GENRE.ACTION);
        Movie movie2 = new Movie("bet berl", 190, GENRE.ACTION);
        Movie movie3 = new Movie("Some boring movie", 100);
        Movie movie4 = new Movie("The movie of the unknown", 200000);
        cinema.addMovie(movie1);
        cinema.addMovie(movie2);
        cinema.addMovie(movie3);
        cinema.addMovie(movie4);

        //cinema.printMovies(GENRE.ACTION);
        System.out.println("The average is: " + cinema.getAverageDuration());
        Movie foundMovie = cinema.findMovie("Some boring movie");
        if (foundMovie != null) {
            foundMovie.setDuration(-100);
            assert (foundMovie.getDuration() > 0);
        }

        foundMovie.setDuration(10000);
        assert (foundMovie.getDuration() == cinema.findMovie(foundMovie.getTitle()).getDuration());

    }
}