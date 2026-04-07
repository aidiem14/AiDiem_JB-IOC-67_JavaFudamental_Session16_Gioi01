package Gioi01;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChatApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Message> messages = new ArrayList<>();
        DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            String sender = sc.nextLine();

            if (sender.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            String content = sc.nextLine();

            messages.add(new Message(sender, content));

            System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày:");
            String action = sc.nextLine();

            switch (action.toLowerCase()) {
                case "history":
                    System.out.println("Lịch sử chat:");
                    for (Message msg : messages) {
                        System.out.println(msg.toString());
                    }
                    break;

                case "filter":
                    System.out.println("Nhập tên người gửi để lọc:");
                    String filterSender = sc.nextLine();
                    System.out.println("Tin nhắn từ " + filterSender + ":");

                    messages.stream()
                            .filter(m -> m.getSender().equalsIgnoreCase(filterSender))
                            .forEach(m -> System.out.println(m.toString()));
                    break;

                case "date":
                    System.out.println("Nhập ngày (dd-MM-yyyy):");
                    String dateStr = sc.nextLine();

                    try {
                        LocalDate filterDate = LocalDate.parse(dateStr, dateFmt);
                        System.out.println("Tin nhắn trong ngày " + filterDate + ":");

                        messages.stream()
                                .filter(m -> m.getTimestamp().toLocalDate().equals(filterDate))
                                .forEach(m -> System.out.println(m.toString()));

                    } catch (DateTimeParseException e) {
                        System.out.println("Sai định dạng ngày. Vui lòng nhập đúng chuẩn dd-MM-yyyy.");
                    }
                    break;

                default:
                    break;
            }
        }
    }
}
