public class Book extends Library{

        private int bookID = 0;
        private String ISBN;
        private String bookTitle;
        private String bookAuthor;
    
        public void setbook(String ISBN, String bookTitle, String bookAuthor){
    
            this.ISBN = ISBN;
            this.bookTitle = bookTitle;
            this.bookAuthor = bookAuthor;
    
            this.bookID++;
    
            addBooks(this.bookID, this.ISBN, this.bookTitle, this.bookAuthor);
    
        }
    
        public void setBookDetails(String Booktitle, int attributeset, String newattribute){
    
            // 1 ISBN 2 Title 3 Author
    
            int size = Library.BookID.size();
    
            for(int x = 0; x<size; x++){
    
                if(Booktitle.equals(BookTitle.get(x))){
    
                    switch(attributeset){
    
                        case 1:
                        setBookISBN(x, newattribute);
                        break;
    
                        case 2:
                        setBookTitle(x, newattribute);
                        break;
    
                        case 3:
                        setBookAuthor(x, newattribute);
                        break;
    
                    }
    
                    break;
    
                }
    
                System.out.println("No Book found!");
    
    
            }
    
        }
    
        
    
        
    
    

    

    
}
