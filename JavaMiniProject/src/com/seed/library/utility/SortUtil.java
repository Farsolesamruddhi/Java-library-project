package com.seed.library.utility;
import com.seed.library.Book;
import java.util.Collections;
import java.util.List;
public class SortUtil 
{
	public static void sortByName(List<Book>books)
	{
		Collections.sort(books, new CompareBooksByName());
		
		
	}
	public static void sortByPrice(List<Book>books)
	{
		Collections.sort(books, new CompareBooksByPrice());
	}

}
