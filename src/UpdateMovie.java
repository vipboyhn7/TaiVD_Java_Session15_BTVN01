import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UpdateMovie {
    public static void updateMovie(MovieManager<Movie> manager, String id) {
        Movie movieUpdate;
        try {
            movieUpdate = manager.findById(id);
        } catch (IllegalArgumentException e) {
            Helper.printError(e.getMessage());
            return;
        }

        int choice = -1;
        do {
            System.out.println("\n------- ĐANG SỬA PHIM: " + movieUpdate.getTitle() + " -------");
            System.out.println("1. Tên phim (Hiện tại: " + movieUpdate.getTitle() + ")");
            System.out.println("2. Đạo diễn (Hiện tại: " + movieUpdate.getDirector() + ")");
            System.out.println("3. Ngày công chiếu (Hiện tại: " + DateTimeFormatter.ofPattern("dd-MM-yyyy").format(movieUpdate.getReleaseDate()) + ")");
            System.out.println("4. Điểm rating (Hiện tại: " + movieUpdate.getRating() + ")");
            System.out.println("0. Hoàn tất & Thoát menu sửa");

            choice = Helper.validateInt("Nhập phần bạn muốn sửa: ");

            switch (choice) {
                case 1 -> updateTitle(movieUpdate);
                case 2 -> updateDirector(movieUpdate);
                case 3 -> updateReleaseDate(movieUpdate);
                case 4 -> updateRating(movieUpdate);
                case 0 -> System.out.println("Cập nhật hoàn tất!");
                default -> System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        } while (choice != 0);
    }

    private static void updateTitle(Movie movie) {
        String newTitle = Helper.validateString("Nhập tên phim mới: ");
        movie.setTitle(newTitle);
        System.out.println("Cập nhật TÊN PHIM thành công!");
    }

    private static void updateDirector(Movie movie) {
        String newDirector = Helper.validateString("Nhập tên đạo diễn mới: ");
        movie.setDirector(newDirector);
        System.out.println("Cập nhật ĐẠO DIỄN thành công!");
    }

    private static void updateReleaseDate(Movie movie) {
        LocalDate newDate = Helper.validateDate("Nhập ngày công chiếu mới (yyyy-MM-dd): ");
        movie.setReleaseDate(newDate);
        System.out.println("Cập nhật NGÀY CÔNG CHIẾU thành công!");
    }

    private static void updateRating(Movie movie) {
        float newRating = Helper.validateFloat("Nhập điểm rating mới (0.0 - 10.0): ");
        movie.setRating(newRating);
        System.out.println("Cập nhật ĐIỂM RATING thành công!");
    }
}