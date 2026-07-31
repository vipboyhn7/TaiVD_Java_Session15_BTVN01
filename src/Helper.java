import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Helper {
    public static final Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static String validateString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public static int validateInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                printError("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
            }
        }
    }

    public static float validateFloat(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                float val = Float.parseFloat(sc.nextLine().trim());
                if (val < 0.0 || val > 10.0) {
                    printError("Lỗi: Rating phải nằm trong khoảng từ 0.0 đến 10.0!");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                printError("Lỗi: Rating phải là một số thực (ví dụ: 8.5)!");
            }
        }
    }

    public static LocalDate validateDate(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = sc.nextLine().trim();
                return LocalDate.parse(input, DATE_TIME_FORMATTER);
            } catch (DateTimeParseException e) {
                printError("Lỗi: Ngày phát hành không đúng định dạng dd-MM-yyyy (18-04-1997)!");
            }
        }
    }

    public static void printError(String message) {
        System.out.println("\u001B[31m" + message + "\n\u001B[0m");
    }
}
