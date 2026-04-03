package Test;

import java.io.File;
import java.util.List;

import Controller.MovieController;
import Model.Movie;
import Model.Rating;
import Model.CsvUtil;
import View.MovieGUI;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        try {
            File moviesFile = new File("data/movies.csv");
            File ratingsFile = new File("data/target.csv");

            List<Movie> movies = CsvUtil.readMovies(moviesFile);
            List<Rating> ratings = CsvUtil.readRatings(ratingsFile);

            double likeThreshold = 4.0;
            MovieController controller = new MovieController(movies, ratings, likeThreshold);

            SwingUtilities.invokeLater(() -> {
                MovieGUI gui = new MovieGUI(controller);
                gui.setVisible(true);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}