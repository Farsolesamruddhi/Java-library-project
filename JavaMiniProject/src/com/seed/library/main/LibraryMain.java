package com.seed.library.main;

import com.seed.library.Book;
import com.seed.library.utility.StoreUtil;
import com.seed.library.utility.PrintUtil;
import com.seed.library.utility.SortUtil;

import java.util.HashSet;
import java.util.Set;

public class LibraryMain {
 public static void main(String[] args) {
     // Create Book objects
     Set<String> authors1 = new HashSet<>();
     authors1.add("Author A");
     authors1.add("Author B");
     Book book1 = new Book(1, "Book One", authors1, 10.99);

     Set<String> authors2 = new HashSet<>();
     authors2.add("Author C");
     Book book2 = new Book(2, "Book Two", authors2, 15.50);

     Set<String> authors3 = new HashSet<>();
     authors3.add("Author D");
     authors3.add("Author E");
     Book book3 = new Book(3, "Book Three", authors3, 8.75);

     // Create StoreUtil object
     StoreUtil<Book> storeUtil = new StoreUtil<>();

     // Add books in StoreUtil
     storeUtil.addRecord(book1);
     storeUtil.addRecord(book2);
     storeUtil.addRecord(book3);

     // Get no of books
     System.out.println("Number of books: " + storeUtil.getNoOfRecords());

     // Print list of books
     System.out.println("\nOriginal list of books:");
     PrintUtil.printRecords(storeUtil.getRecords());

     // Sort books by name in ascending order
     SortUtil.sortByName(storeUtil.getRecords());

     // Print sorted list of books
     System.out.println("\nBooks sorted by name:");
     PrintUtil.printRecords(storeUtil.getRecords());

     // Sort books by price in ascending order
     SortUtil.sortByPrice(storeUtil.getRecords());

     // Print sorted list of books
     System.out.println("\nBooks sorted by price:");
     PrintUtil.printRecords(storeUtil.getRecords());
 }
}
