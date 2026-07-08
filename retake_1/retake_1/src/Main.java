import java.util.Scanner;
void main() {
    Book[] books=new Book[5];
    Library library=new Library("Naryn");
    Member[] members=new Member[2];
    int j=0;
    for (int i=0; i<5; i++){
        if(i%2==0){
            books[i]=new Book("Abay zholy", "Auezov", "11111", true, 1000+i);
            library.addBook(books[i]);
        }
        else {
            books[i]=new Book("Abay zholy", "Auezov", "11111", false, 1000+i);
            library.addBook(books[i]);
            members[j]=new Member("Aryn",2000+j, "+77082220203");
            j++;
        }
    }
    library.showAllBooks();
    library.showAllMembers();
    library.showAvailableBooks();



}