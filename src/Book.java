class Book {
    int id;
    String title;
    double price;

   
    Book(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

   
    void display() {
        System.out.println(id + " " + title + " " + price);
    }
}