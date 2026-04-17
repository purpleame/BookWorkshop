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
                    System.out.println("Which book to check out? Type the book id.\n");
                    int displayCount = 1;
                    boolean loopBookChoice = true;
                    for (int i = 0; i < books.length; i++) {
                        // check if checked out
                        if (books[i].getIsCheckedOut() == false) {
                            System.out.println("Book " + displayCount + ": " + books[i].getTitle());
                            System.out.println("Book ID: " + books[i].getId());
                            System.out.println();
                            displayCount++;
                        }
                    }
                    int bookChoice = input.nextInt();
                    while (loopBookChoice) {
                        if (bookChoice == books[0].getId()) {
                            books[0].checkIn();
                            System.out.println(books[0].getTitle() + " is checked out!\n");
                            books[0].setIsCheckedOut(true);
                            break;
                        } else if (bookChoice == books[1].getId()) {
                            books[1].checkIn();
                            System.out.println(books[1].getTitle() + " is checked out!\n");
                            books[1].setIsCheckedOut(true);
                            break;
                        } else if (bookChoice == books[4].getId()) {
                            books[4].checkIn();
                            System.out.println(books[4].getTitle() + " is checked out!\n");
                            books[4].setIsCheckedOut(true);
                        } else {
                            System.out.println("Please enter the correct ID of the listed books.");
                            break;
                        }
                    }
                    break;
                case 4:
                    System.out.println("Which book to check back in? Type the book id.\n");
                    displayCount = 1;
                    loopBookChoice = true;
                    for (int i = 0; i < books.length; i++) {
                        // check if checked out
                        if (books[i].getIsCheckedOut() == true) {
                            System.out.println("Book " + displayCount + ": " + books[i].getTitle());
                            System.out.println("Book ID: " + books[i].getId());
                            System.out.println();
                            displayCount++;
                        }
                    }
                    bookChoice = input.nextInt();
                    while (loopBookChoice) {
                        if (bookChoice == 808) {
                            books[2].checkIn();
                            System.out.println(books[2].getTitle() + " is checked in!\n");
                            books[2].setIsCheckedOut(false);
                            break;
                        } else if (bookChoice == 102) {
                            books[3].checkIn();
                            System.out.println(books[3].getTitle() + " is checked in!\n");
                            books[3].setIsCheckedOut(false);
                            break;
                        } else {
                            System.out.println("Please enter the correct ID of the listed books.");
                            break;
                        }
                    }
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
}

