package com.pluralsight;

public class Book {
    // properties
    private int id = 0;
    private String isbn = "";
    private String title = "";
    private Boolean isCheckedOut = false;
    private String checkedOutTo = "";

    // getters
    public int getId() { return this.id; }
    public String getIsbn() { return this.isbn; }
    public String getTitle() { return this.title; }
    public String getCheckedOutTo() { return this.checkedOutTo; }
    public Boolean getIsCheckedOut() { return this.isCheckedOut; }
    // setters
    public void setId(int set) { this.id = set; }
    public void setIsbn(String set) { this.isbn = set; }
    public void setTitle(String set) { this.title = set; }
    public void setCheckedOutTo(String set) { this.checkedOutTo = set; }
    public void setIsCheckedOut(Boolean set) { this.isCheckedOut = set; }

    // methods
    public static Book[] bookArrayInit() {
        return new Book[] {
                sixSevenBookInit(),
                hawkTuahInit(),
                robertNoyceInit(),
                cleanCodeInit(),
                pragmaticProgrammerInit()
        };
    }

    public void checkOut(String name) {
        this.checkedOutTo = name;
        this.isCheckedOut = true;
    }

    public void checkIn() {
        this.checkedOutTo = "";
        this.isCheckedOut = false;
    }

    public static Book sixSevenBookInit() {
        Book sixSevenBook = new Book();
        sixSevenBook.id = 67;
        sixSevenBook.isbn = "979-8267160049";
        sixSevenBook.title = "6...7... SIX SEVEN!: The Ultimate Six-Seven Activity Book";
        return sixSevenBook;
    }

    public static Book hawkTuahInit() {
        Book hawkTuahBook = new Book();
        hawkTuahBook.id = 101;
        hawkTuahBook.isbn = "979-8329714326";
        hawkTuahBook.title = "The Hawk Tuah Joke Book";
        return hawkTuahBook;
    }

    public static Book robertNoyceInit() {
        Book robertNoyceBook = new Book();
        robertNoyceBook.id = 808;
        robertNoyceBook.isbn = "978-0195163438";
        robertNoyceBook.title = "The Man Behind the Microchip: Robert Noyce and the Invention of Silicon Valley";
        return robertNoyceBook;
    }

    public static Book cleanCodeInit() {
        Book cleanCodeBook = new Book();
        cleanCodeBook.id = 102;
        cleanCodeBook.isbn = "978-0132350884";
        cleanCodeBook.title = "Clean Code: A Handbook of Agile Software Craftsmanship";
        return cleanCodeBook;
    }

    public static Book pragmaticProgrammerInit() {
        Book pragmaticBook = new Book();
        pragmaticBook.id = 103;
        pragmaticBook.isbn = "978-0135957059";
        pragmaticBook.title = "The Pragmatic Programmer: Your Journey To Mastery";
        return pragmaticBook;
    }

}
