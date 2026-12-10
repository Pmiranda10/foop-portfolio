public class LibraryBook{
    private String title;
    private String author;
    private int copies;
    private int borrowed;
    
    public LibraryBook(String title, String author, int copies){
        this.title = title;
        this.author = author;
        this.copies = copies;
        borrowed = 0;
    }
    public String getTitle(){
        return title;
    }
    public int getAvailable(){
        return copies - borrowed;
    }
    public boolean borrow(){
        if (getAvailable() <= 0){
            return false;
        }
        borrowed = borrowed + 1;
        return true;
    }
    public boolean returnBook(){
        if (borrowed < 1){
            return false;
        }
        borrowed = borrowed - 1;
        return true;
    }
    public void showInfo() {
        int available = getAvailable();
        System.out.println(title + " by " + author + ": " + available + " of " + copies + " available");
    }
}