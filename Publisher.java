package Book_Publisher;

class Publisher {
    private String name;
    private String location;

    public Publisher(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }
}

class Book {
    private String title;
    private String author;
    private int year;
    private Publisher publisher;

    public Book(String title, String author, int year, Publisher publisher) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.publisher = publisher;
    }

    @Override
    public String toString() {
        return "'" + title + "' by " + author + " (" + year + "), published by " + publisher.getName();
    }
}


