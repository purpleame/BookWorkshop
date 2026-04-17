package com.pluralsight;

import java.util.Scanner;

public class Bookshop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;
        boolean programLoop = true;

        // init books and assigns
        Book[] books = Book.bookArrayInit();
        // to test checked out books
        books[2].checkOut("Bobby Tables");
        books[3].checkOut("David Smith");


        System.out.println("Welcome to the bookstore, select your options: ");
        while (programLoop) {
            switch (scannerHandlerInt()) {
                case 1:
                    System.out.println("Available Books:\n");
                    availableLister(books);
                    break;
                case 2:
                    System.out.println("Checked Out Books:\n");
                    checkedOutLister(books);
                    break;
                case 3:
                    checkOutBook(books, input);
                    break;
                case 4:
                    checkInBook(books, input);
                    break;
                case 5:
                    System.out.println("Goodbye.");
                    programLoop = false;
                    break;
            }
        }
    }

    // to handle if the user put in a letter or an out-of-bounds number
    public static int scannerHandlerInt() {
        Scanner inputInt = new Scanner(System.in);
        int choice;
        while (true) {
            System.out.println("Press 1 to see available books, otherwise press 2 for checked out books.\n" +
                    "Press 3 to check out a book or 4 to check in a book, press 5 to exit.");
            if (inputInt.hasNextInt()) {
                choice = inputInt.nextInt();
                if (choice >= 1 && choice <= 5) {
                    break;
                } else {
                    System.out.println("Please put in number 1-5.");
                    inputInt.next();
                }
            }
            System.out.println("Please put in number 1-5.");
            inputInt.next();
        }
        return choice;
    }

    public static void availableLister(Book[] books) {
        for (int i = 0; i < books.length; i++) {
            // check if checked in
            if (books[i].getIsCheckedOut() == false) {
                System.out.println("Book ID: " + books[i].getId());
                System.out.println("Book Title: " + books[i].getTitle());
                System.out.println("Book ISBN: " + books[i].getIsbn());
                System.out.println();
            }
        }
    }

    public static void checkedOutLister(Book[] books) {
        for (int i = 0; i < books.length; i++) {
            // check if checked out
            if (books[i].getIsCheckedOut() == true) {
                System.out.println("Book ID: " + books[i].getId());
                System.out.println("Book Title: " + books[i].getTitle());
                System.out.println("Book ISBN: " + books[i].getIsbn());
                System.out.println("Book is checked out to: " + books[i].getCheckedOutTo());
                System.out.println();
            }
        }
    }

    public static void checkOutBook(Book[] books, Scanner input) {
        System.out.println("Which book to check out? Type the book id.\n");

        for (int i = 0; i < books.length; i++) {
            if (!books[i].getIsCheckedOut()) {
                System.out.println("ID: " + books[i].getId() + " | Title: " + books[i].getTitle());
            }
        }

        int id = input.nextInt();
        input.nextLine();

        for (int i = 0; i < books.length; i++) {
            if (books[i].getId() == id && !books[i].getIsCheckedOut()) {
                System.out.print("Enter your name: ");
                String name = input.nextLine();
                books[i].checkOut(name);
                System.out.println(books[i].getTitle() + " has been checked out!\n");
                return;
            }
        }
        System.out.println("Book ID not found or already checked out.");
    }

    public static void checkInBook(Book[] books, Scanner input) {
        System.out.println("Which book to check back in? Type the book id.\n");

        for (int i = 0; i < books.length; i++) {
            if (books[i].getIsCheckedOut()) {
                System.out.println("ID: " + books[i].getId() + " | Title: " + books[i].getTitle());
            }
        }

        int id = input.nextInt();

        for (int i = 0; i < books.length; i++) {
            if (books[i].getId() == id && books[i].getIsCheckedOut()) {
                books[i].checkIn();
                System.out.println(books[i].getTitle() + " is checked back in!\n");
                return;
            }
        }
        System.out.println("Book ID not found or was not checked out.");
    }
}

