//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Exceptional Library Tester
// Course:   CS 300 Spring 2025
//
// Author:   Ayush Patra
// Email:    apatra8@wisc.edu
// Lecturer: Mouna Kacem
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
//  I helped my roommate Rupak with the logic for some of the Tester methods
//
//
///////////////////////////////////////////////////////////////////////////////


import java.text.ParseException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Arrays;

/**
 * This class tests the methods of ExceptionalLibrary Class insuring that everything is accounted
 * for. The invalid input testers should catch exceptions.
 * @author Ayush Patra
 */
public class ExceptionalLibraryTester {
    /**
     * Checks the addBook() method for correct exception throws
     * @return true if the test passes, false otherwise
     */
    public static boolean testAddBookInvalidInputs(){
        try{
            ExceptionalLibrary.addBook("",null);
            return false;
        }catch(IllegalArgumentException e){
            return true;
        }
    }
    /**
     * Checks the addBook() method for correct behavior when adding a book
     * @return true if the test passes, false otherwise
     */
    public static boolean testAddBookValidInputs(){
        ExceptionalLibrary.resetLibrarySystem();
        ExceptionalLibrary.addBook("Harry Potter", "Jk Rowling");
        Book[] arr = ExceptionalLibrary.getBooks();
        String expectedAuthor = "Jk Rowling";
        if(arr[0].getAuthor().equals(expectedAuthor)){
            return true;
        }
        return false;
    }
    /**
     * Checks the removeBook() method for intended behavior when the book is not present.
     * @return true if the test passes, false otherwise
     */
    public static boolean testRemoveBookInvalidInputs() {
        // Scenario 1: Book not found
        ExceptionalLibrary.resetLibrarySystem();
        {
            try {
                ExceptionalLibrary.removeBook(1);
                System.out.println("Scenario 1 Failed");
                return false;
            } catch (NoSuchElementException e) {

            }
        }
        // Scenario 2: Book is borrowed should call for exception
        {
            try{
                ExceptionalLibrary.addBook("Harry Potter", "JK Rowling");
                Book [] arr = ExceptionalLibrary.getBooks();
                arr[0].borrowBook(28);
                ExceptionalLibrary.removeBook(1);
                System.out.println("Scenario 2 Failed");
                return false;
            }catch(IllegalStateException ignored){

            }
        }
        return true;
    }
    /**
     * Checks the removeBook() method for intended behavior when the book is present.
     * @return true if the test passes, false otherwise
     */
    public static boolean testRemoveBookValidInputs(){
        ExceptionalLibrary.resetLibrarySystem();
        ExceptionalLibrary.addBook("Harry Potter", "JK Rowling");
       Book actual =  ExceptionalLibrary.removeBook(1);
       if(actual.getAuthor().equals("JK Rowling")){
           return true;
       }
        return false;
    }

    /**
     * Tests the various methods for finding books (ID, author) and whether they are throwing exceptions properly
     * @return true if the test passes, false otherwise
     */
    public static boolean testFindBooksInvalidInputs(){
        // Scenario 1: Finding Books by ID
        {
            ExceptionalLibrary.resetLibrarySystem();
            ExceptionalLibrary.addBook("Harry Potter", "JK Rowling");
            ExceptionalLibrary.addBook("Percy Jackson", "Rick Riordan");
            try {
                ExceptionalLibrary.findBookById(3);
                return false;
            } catch (NoSuchElementException e) {

            }
        }
        // Scenario 2: Finding books by author
        {
            ExceptionalLibrary.resetLibrarySystem();
            ArrayList<Book> expected = new ArrayList<Book>();
            if(!ExceptionalLibrary.findBookByAuthor("Jk Rowling").equals(expected)){
                System.out.println("Find by author invalid Inputs does not work");
                return false;
            }
        }
        return true;
    }
    /**
     * Tests the various methods for finding books (ID, author) in the case where the books are present
     * @return true if the test passes, false otherwise
     */
    public static boolean testFindBooksValidInputs(){
        // Scenario 1: Finding Books by ID
        {
            ExceptionalLibrary.resetLibrarySystem();
            ExceptionalLibrary.addBook("Harry Potter", "JK Rowling");
            ExceptionalLibrary.addBook("Percy Jackson", "Rick Riordan");
            ExceptionalLibrary.addBook("Legend", "Marie Lu");
            Book actual = ExceptionalLibrary.findBookById(2);
            if (!actual.getTitle().equals("Percy Jackson")) {
                return false;
            }
        }
        // Scenario 2: Finding Books by author
        {
            ExceptionalLibrary.resetLibrarySystem();
            ExceptionalLibrary.addBook("Harry Potter", "JK Rowling");
            ExceptionalLibrary.addBook("Percy Jackson", "Rick Riordan");
            ExceptionalLibrary.addBook("Legend", "Marie Lu");
            ArrayList<Book> expected = new ArrayList<Book>();
            expected.add(new Book("Harry Potter", "JK Rowling"));
            if(!ExceptionalLibrary.findBookByAuthor("Jk Rowling").get(0).getTitle().equals(expected
              .get(0).getTitle())){
                System.out.println("Find by author valid Inputs does not work");
                return false;
            }

        }
        return true;
    }

    /**
     * Checks the addSubscriber() method for correct exception throws
     * @return true if the test passes, false otherwise
     */
    public static boolean testAddSubscriberInvalidInputs(){
        // scenario 1: where the name and address are blank it should throw an
        // IllegalArgumentException
        {
            try {
                ExceptionalLibrary.addSubscriber("", "2080", "");
            } catch (InstantiationException e) {
                return false;
            } catch (ParseException e) {
                return false;
            }catch (IllegalArgumentException e) {

            }
        }
        // scenario 2: checks if the parse exception works
        {
            try {
                ExceptionalLibrary.addSubscriber("Jon", "10000", "2534");
            } catch (IllegalArgumentException e) {
                return false;
            } catch (InstantiationException e) {
                return false;
            } catch (ParseException e) {

            }
        }

        return  true;
    }
    /**
     * Checks the addSubscriber() method for correct behavior (when exceptions aren't thrown)
     * @return true if the test passes, false otherwise
     */
    public static boolean testAddSubscriberValidInputs(){
        ExceptionalLibrary.resetLibrarySystem();
        {
            try {
                ExceptionalLibrary.addSubscriber("Jon", "1056", "2534");
            } catch (IllegalArgumentException e) {
                return false;
            } catch (InstantiationException e) {
                return false;
            } catch (ParseException e) {
                return false;
            }
        }
        return true;
    }

    /**
     * Tests the parsePinCode() method for correct exception throws
     * @return true if the test passes, false otherwise
     */
    public static boolean testParsePinCodeInvalidInputs(){
        ExceptionalLibrary.resetLibrarySystem();
        {
            try {
                ExceptionalLibrary.parsePinCode("shit");
                return false;
            } catch (ParseException e) {

            }
        }
        {
            try {
                ExceptionalLibrary.parsePinCode("12");
                return false;
            } catch (ParseException e) {

            }
        }
        return true;
    }
    /**
     * Tests the parsePinCode() method for intended behavior
     * @return true if the test passes, false otherwise
     */
    public static boolean testParsePinCodeValidInputs()  {
        ExceptionalLibrary.resetLibrarySystem();

        try {
            int actual = ExceptionalLibrary.parsePinCode("1435");
            int expected = 1435;
            return actual == expected;
        } catch (ParseException e) {
            return false;
        }
    }




    public static void main(String[] args) {
        System.out.println("Running tests:");
        System.out.println("testAddBookInvalidInputs(): " + (testAddBookInvalidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testAddBookValidInputs(): " + (testAddBookValidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testRemoveBookInvalidInputs(): " + (testRemoveBookInvalidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testRemoveBookValidInputs(): " + (testRemoveBookValidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testFindBooksInvalidInputs(): " + (testFindBooksInvalidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testFindBooksValidInputs(): " + (testFindBooksValidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testAddSubscriberInvalidInputs(): " + (testAddSubscriberInvalidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testAddSubscriberValidInputs(): " + (testAddSubscriberValidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testParsePinCodeInvalidInputs(): " + (testParsePinCodeInvalidInputs() ? "PASSED" : "FAILED"));
        System.out.println("testParsePinCodeValidInputs(): " + (testParsePinCodeValidInputs() ? "PASSED" : "FAILED"));
        System.out.println("ALL TESTS: " + (testAddBookInvalidInputs() && testAddBookValidInputs() &&
            testRemoveBookInvalidInputs() && testRemoveBookValidInputs() && testFindBooksInvalidInputs() &&
            testFindBooksValidInputs() && testAddSubscriberInvalidInputs() && testAddSubscriberValidInputs() &&
            testParsePinCodeInvalidInputs() && testParsePinCodeValidInputs() ? "PASSED" : "FAILED"));
    }
}
