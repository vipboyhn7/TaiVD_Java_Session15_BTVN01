import java.util.ArrayList;
import java.util.List;

public class MovieManager<T extends Movie> {
    private final List<T> movies = new ArrayList<>();

    public void addMovie(T movie) {
        boolean isDuplicated = movies.stream().anyMatch(m -> m.getId().equals(movie.getId()));
        if (isDuplicated) {
            throw new IllegalArgumentException("Mã phim đã tồn tại !!");
        }
        movies.add(movie);
        System.out.println("Thêm phim thành công !");
    }

    public void removeMovie(String id) {
        boolean isRemoved = movies.removeIf(movie -> movie.getId().equals(id));
        if (isRemoved) {
            System.out.println("Xóa phim thành công !");
        } else {
            throw new IllegalArgumentException("Mã phim không tồn tại trong hệ thống !");
        }
    }

    public void updateMovie(String id, T movie) {
        T movieUpdate = findById(id);

        movieUpdate.setTitle(movie.getTitle());
        movieUpdate.setDirector(movie.getDirector());
        movieUpdate.setReleaseDate(movie.getReleaseDate());
        movieUpdate.setRating(movie.getRating());
        System.out.println("Cập nhật phim thành công !");
    }

    public void displayMovie() {
        System.out.println("------------------- DANH SÁCH PHIM ---------------------");
        movies.forEach(System.out::println);
        System.out.println("--------------------------------------------------------");
    }

    public void searchMovieByName(String title) {
        System.out.printf("------------------- DANH SÁCH PHIM TÌM KIẾM THEO TÊN (%S) ---------------------%n", title);
        List<T> results = movies.stream()
                .filter(movie -> movie.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();

        if (results.isEmpty()) {
            System.out.println("Không tìm thấy phim nào phù hợp!");
        } else {
            results.forEach(System.out::println);
        }
        System.out.println("-------------------------------------------------------------------------------------");
    }

    public void searchMovieByRatingMin(float rating) {
        System.out.printf("------------------- DANH SÁCH PHIM TÌM KIẾM THEO TÊN (%S) ---------------------%n", rating);
        List<T> results = movies.stream()
                .filter(m -> m.getRating() >= rating)
                .toList();
        if (results.isEmpty()) {
            System.out.println("Không tìm thấy phim nào phù hợp!");
        } else {
            results.forEach(System.out::println);
        }
        System.out.println("-------------------------------------------------------------------------------------");
    }


    public T findById(String id) {
        return movies.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Mã phim không tồn tại trong hệ thống !"));
    }

    public boolean existsById(String id) {
        return movies.stream().anyMatch(m -> m.getId().equalsIgnoreCase(id));
    }
}
