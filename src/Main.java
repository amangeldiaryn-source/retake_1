import java.util.Scanner;
void main() {
    Book[] books = new Book[5];
    Library library = new Library("Naryn");
    Member[] members = new Member[2];
    int j = 0;

    for (int i = 0; i < 5; i++) {
        if (i % 2 == 0) {
            books[i] = new Book("Abay zholy", "Auezov", "11111-" + i, true, 1000 + i);
            library.addBook(books[i]);
        } else {
            books[i] = new Book("Abay zholy", "Auezov", "11111-" + i, false, 1000 + i);
            library.addBook(books[i]);

            if (j == 0) {
                members[j] = new Reader("Aryn", 2000 + j, "+77082220203");
            } else {
                members[j] = new Staff("Arman", 2000 + j, "+77083330304");
            }
            library.addMember(members[j]);
            j++;
        }
    }

    library.showAllBooks();
    library.showAllMembers();
    library.showAvailableBooks();


}