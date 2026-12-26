import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DoublyLinkedList list = new DoublyLinkedList();
        int choice;

        do {
            System.out.println("\n===== Movie Watchlist 🎬 =====");
            System.out.println("1. إضافة فيلم");
            System.out.println("2. عرض الأفلام");
            System.out.println("3. بحث عن فيلم");
            System.out.println("4. تعديل فيلم");
            System.out.println("5. حذف فيلم");
            System.out.println("0. خروج");
            System.out.print("اختر: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("ID: "); int id = input.nextInt(); input.nextLine();
                System.out.print("اسم الفيلم: "); String title = input.nextLine();
                System.out.print("النوع: "); String genre = input.nextLine();
                System.out.print("السنة: "); int year = input.nextInt();
                System.out.print("التقييم: "); double rating = input.nextDouble();
                list.addMovie(new Movie(id, title, genre, year, rating));
            } else if (choice == 2) {
                list.displayMovies();
            } else if (choice == 3) {
                System.out.print("ابحث بالـ ID: "); int id = input.nextInt();
                Movie m = list.searchMovie(id);
                if (m != null) System.out.println("وجدته: " + m.title + " - " + m.rating);
                else System.out.println("غير موجود ❌");
            } else if (choice == 4) {
                System.out.print("ID الفيلم المراد تعديله: "); int id = input.nextInt(); input.nextLine();
                System.out.print("الاسم الجديد: "); String title = input.nextLine();
                System.out.print("التقييم الجديد: "); double rating = input.nextDouble();
                list.editMovie(id, title, rating);
            } else if (choice == 5) {
                System.out.print("ID الفيلم المراد حذفه: "); int id = input.nextInt();
                list.deleteMovie(id);
            }
        } while (choice != 0);

        System.out.println("مع السلامة 👋");
    }
}
