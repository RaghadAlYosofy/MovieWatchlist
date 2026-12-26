public class DoublyLinkedList {
    Movie head;
    Movie tail;

    public DoublyLinkedList() {
        head = null;
        tail = null;
    }

    // 1. دالة الإضافة Add
    public void addMovie(Movie newMovie) {
        if (head == null) {
            head = tail = newMovie;
        } else {
            tail.next = newMovie;
            newMovie.prev = tail;
            tail = newMovie;
        }
        System.out.println("تمت إضافة الفيلم بنجاح ✅");
    }

    // 2. دالة العرض Display
    public void displayMovies() {
        if (head == null) {
            System.out.println("القائمة فارغة ❌");
            return;
        }
        Movie current = head;
        System.out.println("\n--- قائمة الأفلام ---");
        while (current != null) {
            System.out.println("ID: " + current.id + " | الفيلم: " + current.title + " | النوع: " + current.genre + " | السنة: " + current.year + " | التقييم: " + current.rating);
            current = current.next;
        }
    }

    // 3. دالة البحث Search
    public Movie searchMovie(int id) {
        Movie current = head;
        while (current != null) {
            if (current.id == id) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    // 4. دالة التعديل Edit
    public void editMovie(int id, String newTitle, double newRating) {
        Movie movie = searchMovie(id);
        if (movie != null) {
            movie.title = newTitle;
            movie.rating = newRating;
            System.out.println("تم تعديل الفيلم بنجاح ✅");
        } else {
            System.out.println("الفيلم غير موجود ❌");
        }
    }

    // 5. دالة الحذف Delete
    public void deleteMovie(int id) {
        Movie current = head;
        while (current != null) {
            if (current.id == id) {
                if (current.prev != null) current.prev.next = current.next;
                else head = current.next;

                if (current.next != null) current.next.prev = current.prev;
                else tail = current.prev;

                System.out.println("تم حذف الفيلم بنجاح ✅");
                return;
            }
            current = current.next;
        }
        System.out.println("الفيلم غير موجود ❌");
    }
}
