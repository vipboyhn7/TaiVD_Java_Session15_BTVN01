import java.time.LocalDate;

public class Main {
    public static final MovieManager<Movie> manager = new MovieManager<>();


    public static void main(String[] args) {
        initSampleData();

        while (true) {
            System.out.println("\n=============== CHƯƠNG TRÌNH QUẢN LÝ PHIM ===============");
            System.out.println("1. Thêm phim mới");
            System.out.println("2. Xóa phim theo ID");
            System.out.println("3. Sửa phim theo ID");
            System.out.println("4. Hiển thị danh sách phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim có Rating");
            System.out.println("0. Thoát chương trình");
            System.out.println("=========================================================");
            int choice = Helper.validateInt("Lựa chọn của bạn: ");
            switch (choice) {
                case 1 -> handleAddMovie();
                case 2 -> handleDeleteMovie();
                case 3 -> handleUpdateMovie();
                case 4 -> manager.displayMovie();
                case 5 -> handleSearchTitle();
                case 6 -> searchMovieByRatingMin();
                case 0 -> {
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 0 đến 6.");
            }
        }
    }

    private static void searchMovieByRatingMin() {
        float rating = Helper.validateFloat("Nhập điểm rating cần tìm: ");
        manager.searchMovieByRatingMin(rating);
    }

    private static void handleSearchTitle() {
        String title = Helper.validateString("Nhập tên phim cần tìm: ");
        manager.searchMovieByName(title);
    }

    private static void handleUpdateMovie() {
        System.out.println("\n--- CẬP NHẬT PHIM ---");
        String id = Helper.validateString("Nhập ID phim cần sửa: ");
        UpdateMovie.updateMovie(manager, id);
    }

    private static void handleDeleteMovie() {
        String id = Helper.validateString("Nhập mã phim cần xóa: ");
        try {
            manager.removeMovie(id);
        } catch (IllegalArgumentException e) {
            Helper.printError(e.getMessage());
        }
    }

    private static void handleAddMovie() {
        String id;
        while (true) {
            id = Helper.validateString("Nhập mã phim: ");
            if (manager.existsById(id)) {
                Helper.printError("Mã phim dẫ tồn tại vui lòng nhập lại!");
            } else {
                break;
            }
        }
        String title = Helper.validateString("Nhập tên phim: ");
        String director = Helper.validateString("Nhập tên đạo diễn: ");
        LocalDate releaseDate = Helper.validateDate("Nhập ngày công chiếu phim: ");
        float rating = Helper.validateFloat("Nhập điểm rating: ");

        try {
            manager.addMovie(new Movie(id, title, director, releaseDate, rating));
        } catch (IllegalArgumentException e) {
            Helper.printError(e.getMessage());
        }

    }


    private static void initSampleData() {
        manager.addMovie(new Movie("M01", "Inception", "Christopher Nolan", LocalDate.of(2010, 7, 16), 8.8f));
        manager.addMovie(new Movie("M02", "Mai", "Trần Thành", LocalDate.of(2024, 2, 10), 7.2f));
        manager.addMovie(new Movie("M03", "Interstellar", "Christopher Nolan", LocalDate.of(2014, 11, 7), 8.7f));
    }
}
