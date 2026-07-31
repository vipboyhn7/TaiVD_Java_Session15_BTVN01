import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Movie {
    private String id;
    private String title;
    private String director;
    private LocalDate releaseDate;
    private float rating;

    public Movie() {
    }

    public Movie(String id, String title, String director, LocalDate releaseDate, float rating) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("ID: %-8s | Phim: %-25s | Đạo diễn: %-18s | Ngày PH: %-12s | Rating: %.1f",
                id, title, director, releaseDate.format(formatter), rating);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }
}
