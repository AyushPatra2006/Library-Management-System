//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Exceptional Library
// Course:   CS 300 Spring 2025
//
// Author:   Ayush Patra
// Email:    apatra8@wisc.edu
// Lecturer: Mouna Kacem
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
//  I helped my roommate Rupak with the logic for some of the methods
//
//
///////////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * This class contains all  the methods for a Library Management System.
 * @author Ayush Patra
 */
public class ExceptionalLibrary {
  /**
   * list of the books in the library inventory.
   */
  private static ArrayList<Book> books = new ArrayList<Book>();
  /**
   * list of the subscribers
   */
  private static ArrayList<Subscriber> subscribers = new ArrayList<Subscriber>();
  /**
   * Initializes the library by resetting its state to default or empty. This method creates new,
   * empty lists for the inventory of books and the list of subscribers. Additionally, it calls the
   * Book.resetBookID() method to reset the generator of Book's unique identifiers and ensure a
   * consistent starting state.
   */
  public static void resetLibrarySystem(){
    subscribers.clear(); // clears the list of books
    books.clear(); // clears the list of subscribers
    Book.resetBookId(); // resets the Book ID's
  }
  /**
   * Returns a perfect-size array storing the books present in the list of books in the same order.
   * @return a perfect size array storing the list of books in the library inventory, or
   * null of the list of books is null or empty.
   */
  public static Book[] getBooks(){
    if(books.size()>0) {
      Book[] bookArray = new Book[books.size()];
      for (int i = 0; i < books.size(); i++) { //
        bookArray[i] = books.get(i);
      }
      return bookArray;
    }else{
      return null;
    }
  }
  /**
   * Returns a perfect-size array storing the subscribers present in the list of subscribers
   * in the same order.
   * @return a perfect size array storing the list of subscribers,or null of the
   * list of subscribers is null or empty.
   */
  public static Subscriber[] getSubscribers(){
    if(subscribers.size() >0) {
      Subscriber[] subscriberArray = new Subscriber[subscribers.size()];
      for (int i = 0; i < subscribers.size(); i++) {
        subscriberArray[i] = subscribers.get(i);
      }
      return subscriberArray;
    } else{
      return null;
    }
  }

  /**
   * Adds a new book to the inventory (to the books list). If the book is successfully added,
   * this method displays the following message: "The book " + title + " is successfully added
   * to the library."
   * @param title - title of the Book to be added to the inventory
   * @param author - author of the Book to be added to the inventory
   */
  public static void addBook(String title, String author){
    if(title == null || author == null || title.trim().isEmpty() ||  author.trim().isEmpty()){
      throw new IllegalArgumentException("Error: Invalid inputs!");
    }
    books.add(new Book(title,author));
    System.out.println("The book " + title + " is successfully added to the library.");
  }

  /**
   * Removes a book given its identifier from the library (from books list)
   * @param bookId  - identifier of the book to remove
   * @return a reference to the removed book if the operation is made successfully
   * @throws NoSuchElementException - with the error message "Book not found" if no book with
   * the given identifier is found.
   * @throws IllegalStateException - with the error message "Book unavailable.
   * It was checked out and not yet returned."
   */
  public static Book removeBook(int bookId) {
    for (Book book : books) {
      if (book.getID() == bookId) {
        if (book.getBorrowerCardBarCode() != null) {
          throw new IllegalStateException("Book unavailable. It was checked out and not " +
            "yet returned.");
        }
        return book;
      }
    }
    throw new NoSuchElementException("Book not found");
  }


  /**
   * Adds a new subscriber to the library (to subscribers list). This method displays the following
   * message: "Library card with bar code " + card_bar_code + " is successfully issued to the new
   * subscriber " + name + "."
   *
   * @param name - name of the new subscriber
   * @param pin - 4-digit personal identifier number of the new subscriber
   * @param address - address of the new subscriber
   * @throws InstantiationException - if a new subscriber cannot be created
   * @throws ParseException  - with a descriptive error message if the provided pin is invalid. A
   * valid pin is a four-digit integer in the range 1000 .. 9999 inclusive.
   * @throws IllegalArgumentException - with a descriptive error message if name or address is null
   * or is blank
   */
  public static void addSubscriber(String name, String pin, String address) throws
    InstantiationException, ParseException, IllegalArgumentException{
    if(name == null || address == null || name.trim().isEmpty() || address.trim().isEmpty()){
      throw new IllegalArgumentException("Error either name or address is empty");
    }
    try {
      Subscriber subscriber1 = new Subscriber(name, parsePinCode(pin), address);
      subscribers.add(subscriber1);
      System.out.println("Library card with bar code " + subscriber1.getCARD_BAR_CODE() +
        " is successfully issued to the new subscriber " + name + ".");
    } catch (InstantiationException e){
      throw new InstantiationException("Error: CANNOT create a new subscriber. No more card can " +
        "be issued.");
    }
  }

  /**
   * Parses and validates whether the given string represents a valid PIN code. A valid PIN code is
   * a four-digit integer in the range **1000 to 9999** (inclusive). If the input string is not a
   * valid four-digit integer, a ParseException is thrown.
   * @param s - The input string to be parsed.
   * @return The parsed PIN value if the input is a valid four-digit integer.
   * @throws ParseException - If the input is not a four-digit integer or cannot be parsed.
   */
  public static int parsePinCode(String s) throws ParseException{
    try {
      Integer.parseInt(s);
    } catch (NumberFormatException e) {
      throw new ParseException("Error: PIN must be a numeric four-digit value.", 0);
    }
    if(s.length()>4 || s.length()<4){
      throw new ParseException("Error invalid pin provided. pin needs to between 1000 to 9999"
        , Integer.parseInt(s));
    }
    if(Integer.parseInt(s)<1000||Integer.parseInt(s)>9999){
      throw new ParseException("Error invalid pin provided. pin needs to between 1000 to 9999"
        , Integer.parseInt(s));
    }

    return Integer.parseInt(s);
  }

  /**
   * Retrieves a Book object based on its unique identifier. If a book with the specified ID is not
   * found, this method throws a NoSuchElementException with the message "Book not found".
   * @param bookId - The unique identifier of the book to search.
   * @return A reference to the Book if it is found.
   * @throws NoSuchElementException - with the error message "Book not found" if no book with the
   * given identifier is found.
   */
  public static Book findBookById(int bookId){
    for (int i = 0; i< books.size();i++){
      if (books.get(i).getID() == bookId){
        return books.get(i);
      }
    }
    throw new NoSuchElementException("Book not found");
  }

  /**
   * Searches the library for books written by the given author, using a case-insensitive
   * comparison.
   * @param author - The author of the book(s) to search for.
   * @return An ArrayList containing all Book objects written by the given author. If no matches
   * are found, the method returns an empty list.
   */
  public static ArrayList<Book> findBookByAuthor(String author){
    ArrayList<Book> authorBooks = new ArrayList<Book>();
    for (Book book: books){
      if(book.getAuthor().equalsIgnoreCase(author)){
        authorBooks.add(book);
      }
    }
    return authorBooks;
  }

  /**
   * Finds a subscriber given its cardBarCode. This method displayed the following message:
   * "Error: this card bar code didn't match any of our records." and returns null if
   * the provided cardBarCode did not match with any of the subscribers' card bar codes
   * @param cardBarCode - of the subscriber to find
   * @return a reference to the subscriber if found, otherwise null
   */
  public static Subscriber findSubscriber(int cardBarCode){
    for(Subscriber subscriber: subscribers){
      if(subscriber.getCARD_BAR_CODE() == cardBarCode){
        return subscriber;
      }
    }
    System.out.println("Error: this card bar code didn't match any of our records.");
    return null;
  }

  /**
   * Returns a String representing the list of books in the Library Inventory. The string
   * representation of each book is presented in a separate line The returned string does not
   * include a trailing newline
   * @return a String representation of the inventory of the library, and an empty string is the
   * list of books is empty
   */
  public static String getLibraryInventoryAsString(){
    StringBuilder bookList = new StringBuilder();
    for(int i = 0;i<books.size();i++){
      bookList.append(books.get(i));
      if(i< books.size()-1){
        bookList.append("\n");
      }
    }
    return bookList.toString().trim();
  }

  public static void saveBooks(File file){
    if(file == null){
      System.out.println("Error: File Not Found");
      return;
    }
    try(PrintWriter fileWriter = new PrintWriter(file)){
      for (Book book : books) {
        fileWriter.println(book.getTitle() + ":" + book.getAuthor());
      }
    } catch(FileNotFoundException e){
      System.out.println("Error: File Not Found");
    }
  }
  public static void loadBooks(File file) throws FileNotFoundException{
    if (file.exists()) {
      FileInputStream fileReader = new FileInputStream(file);
      Scanner scnr = new Scanner(fileReader);
      String[] lineParts;
      int lineNumber = 0;
      while (scnr.hasNextLine()) {
        String line = scnr.nextLine().trim();
        if(line.isEmpty()) continue;
        lineNumber++;
        lineParts = line.split(":");
        if(lineParts.length != 2){
          System.out.println("Error: Found incorrectly formatted line in file: " + lineNumber);
          continue;
        }
        books.add(new Book(lineParts[0].trim(), lineParts[1].trim()));
      }
      System.out.println("Books loaded successfully");
    } else {
      throw new FileNotFoundException("Error: File Not Found");
    }
  }

//  public static void main(String[] args) {
//    System.out.println(Integer.parseInt("01999"));
//  }
}