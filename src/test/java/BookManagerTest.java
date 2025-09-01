import org.example.Book;
import org.example.BookManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class BookManagerTest {
    private BookManager bookManager;

    @BeforeEach
    void setup() {
        bookManager = new BookManager();
    }

    @Test
    @DisplayName("Test menambahkan buku")
    void testAddBook() {
        Book buku = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku);
        assertEquals(1, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test menghapus buku yang ada")
    void testRemoveExistingBook() {
        Book buku = new Book("Basis Data", "Erlangga", 2021);
        bookManager.addBook(buku);
        boolean removed = bookManager.removeBook("Basis Data");
        assertTrue(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    // [TUGAS 1] Melengkapi tes yang kosong
    @Test
    @DisplayName("Test menghapus buku yang tidak ada (Harus Passed)")
    void testRemoveNonExistingBook() {
        // Menambahkan buku agar list tidak kosong
        bookManager.addBook(new Book("Buku Ada", "Penulis Ada", 2021));
        // Mencoba menghapus buku yang tidak ada dalam list
        boolean removed = bookManager.removeBook("Buku Tidak Ada");
        // Ekspektasi: method harus mengembalikan false karena tidak ada buku yang dihapus
        assertFalse(removed);
        // Ekspektasi: jumlah buku tetap 1
        assertEquals(1, bookManager.getBookCount());
    }

    // [TUGAS 1] Melengkapi tes yang kosong
    @Test
    @DisplayName("Test mencari buku berdasarkan author (Harus Passed)")
    void testFindBooksByAuthor() {
        bookManager.addBook(new Book("Buku A", "Andi", 2020));
        bookManager.addBook(new Book("Buku B", "Budi", 2021));
        bookManager.addBook(new Book("Buku C", "Andi", 2022));

        // Mencari buku oleh "Andi"
        List<Book> foundBooks = bookManager.findBooksByAuthor("Andi");
        // Ekspektasi: harus menemukan 2 buku
        assertEquals(2, foundBooks.size());
    }

    // [TUGAS 1] Melengkapi tes yang kosong
    @Test
    @DisplayName("Test mendapatkan semua buku (Harus Passed)")
    void testGetAllBooks() {
        bookManager.addBook(new Book("Buku A", "Andi", 2020));
        bookManager.addBook(new Book("Buku B", "Budi", 2021));

        List<Book> allBooks = bookManager.getAllBooks();
        // Ekspektasi: harus mengembalikan 2 buku
        assertEquals(2, allBooks.size());
    }

    // [TUGAS 3] Membuat test case yang gagal
    @Test
    @DisplayName("Test menambahkan buku (Sengaja Dibuat Fail)")
    void testAddBook_ShouldFail() {
        Book buku = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku);
        // Ekspektasi salah: kita mengharapkan jumlah buku 2, padahal seharusnya 1.
        // Ini akan menyebabkan tes gagal.
        assertEquals(2, bookManager.getBookCount());
    }
}