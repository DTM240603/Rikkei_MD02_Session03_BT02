import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte choice;
        int count = 0;
        float totalScore = 0, max = 0, min = 0;

        do {
            System.out.println("=== MENU ===");
            System.out.println("1. Nhập điểm học viên: ");
            System.out.println("2. Hiển thị thống kê: ");
            System.out.println("3. Thoát: ");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextByte();

            if (choice > 3 || choice < 1) {
                System.err.println("Vui lòng chọn lại!");
            }

            switch (choice){
                case 1:
                    float score;

                    do {
                        System.out.print("Nhập điểm: ");
                        score = sc.nextFloat();
                        String rank;

                        if (score != -1) {
                            if (score >= 0 && score <= 10) {
                                if (score >= 9){
                                    rank = "Xuất sắc";
                                } else if (score >= 8) {
                                    rank = "Giỏi";
                                } else if (score >= 7) {
                                    rank = "Khá";
                                } else if (score >= 5) {
                                    rank = "Trung bình";
                                } else {
                                    rank = "Yếu";
                                }
                                System.out.println("Học lực: " + rank);

                                totalScore += score;
                                if (count == 0){
                                    max = score;
                                    min = score;
                                } else {
                                    if (score > max) {
                                        max = score;
                                    }
                                    if (score < min) {
                                        min = score;
                                    }
                                }
                                count++;


                            } else {
                                System.err.println("Điểm không hợp lệ. Nhập lại");
                            }
                        }
                    } while (score != -1);
                    break;

                case 2:
                    if (count == 0) {
                        System.err.println("Chưa có dữ liệu");
                    } else {
                        System.out.println("Số học viên đã nhập: " + count);
                        System.out.println("Điểm trung bình: " + totalScore / count);
                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

                case 3:
                    System.out.println("Kết thúc chương trình.");
                    break;
            }

        } while (choice != 3);
    }
}