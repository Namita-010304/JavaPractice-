package class_practice;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;

class Book
{
	private int id ;
	private String title;
	private String author;
    private int yearPublished;
    private int numberOfPages;
	
    public Book(int id, String title, String author, int yearPublished, int numberOfPages) 
    {
        this.id = id;
        this.title = title; 
        this.author = author;
        this.yearPublished = yearPublished;
        this.numberOfPages = numberOfPages;
    }
    public int getId() 
    {
        return id;
    }
    public String getTitle() 
    {
        return title;
    }
    public String getAuthor() 
    {
    	return author;
    }
    public int getYearPublished() 
    {
        return yearPublished;
    }
    public int getNumberOfPages() 
    {
        return numberOfPages;
    }
    @Override
    public String toString() 
    {
        return "Book{id=" + id +", title='" + title + '\'' + ", author='" + author 
                + '\'' + ", yearPublished=" +yearPublished +", pages=" + numberOfPages + '}';
    }
}
class Library
{
	List<Book> booklist = new ArrayList<>();
	  public void addBook(Book book) 
	  {
	        booklist.add(book);
	    }
	  public List<Book> findBooksByAuthor(String author) 
	  {
	        return booklist.stream()
	                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
	                .collect(Collectors.toList());
	    }
	  public List<Book> findLatestBooks(int yearThreshold) 
	  {
	        return booklist.stream()
	                .filter(b -> b.getYearPublished() > yearThreshold)
	                .collect(Collectors.toList());
	    }

	  public List<Book> findBooksByComplexCriteria(int year, int minPages,String authorSubstring) 
	  {
			return booklist.stream() 
			.filter(b -> b.getYearPublished() > year)
			.filter(b -> b.getNumberOfPages() >= minPages)
			.filter(b -> b.getAuthor()
			.toLowerCase()
			.contains(authorSubstring.toLowerCase()))
			.collect(Collectors.toList()); 
	   }
}
public class LibrarySystem {
	 public static void main(String[] args) {

	        Library library = new Library();
	        library.addBook(new Book(1, "Java Basics", "James Gosling", 2015, 450));
	        library.addBook(new Book(2, "Effective Java", "Joshua Bloch", 2018, 550));
	        library.addBook(new Book(3, "Clean Code", "Robert Martin", 2009, 430));
	        library.addBook(new Book(4, "Java Streams", "Brian Goetz", 2021, 600));
	        library.addBook(new Book(5, "Advanced Java", "James Clear", 2022, 520));

	        
	        System.out.println("Books by author James Gosling:");
	        
	        library.findBooksByAuthor("James Gosling")
	                .forEach(System.out::println);
	        
	        System.out.println("Books published after 2016:");
	        
	        library.findLatestBooks(2016)
	                .forEach(System.out::println);
	        
	        System.out.println("Books by complex criteria:");
	        
	        library.findBooksByComplexCriteria(2015, 500, "ja")
	                .forEach(System.out::println);

	 }
}
