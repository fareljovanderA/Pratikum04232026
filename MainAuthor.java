/*
Nama :Farel Jovander Afdillah
Kelas :Tk1B
*/

package Pratikum_04232026;

public class MainAuthor {
    public static void main(String[] args) {

        // Membuat objek Author
        Author Rin = new Author("Farel", "farel@email.com", 'M');
        System.out.println(Rin);
        // Menampilkan data dengan method display
        System.out.println("=== DATA AUTHOR ===");
        Rin.setEmail("farel@gmail.com");
        Rin.displayInfo();
        System.out.println("\n=== MENGGUNAKAN GETTER ===");
        System.out.println("Nama   is : " + Rin.getName());
        System.out.println("Email  is : " + Rin.getEmail());
        System.out.println("Gender is : " + Rin.getGender());

    }
}