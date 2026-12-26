public class Movie {
    int id;
    String title;
    String genre;
    int year;
    double rating;
    Movie next;
    Movie prev;

    public Movie(int id, String title, String genre, int year, double rating) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
        this.next = null;
        this
