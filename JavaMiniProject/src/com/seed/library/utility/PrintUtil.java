// PrintUtil.java
package com.seed.library.utility;

import com.seed.library.Book;
import java.util.List;

public class PrintUtil {
    public static void printRecords(List<Book> books) {
        for (Book book : books) {
            System.out.println(book);
        }
    }
}