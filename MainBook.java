/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pratikum_04232026;

/**
 *
 * @author Kaizen_Farel
 */
public class MainBook {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Author Rin = new Author("Farel", "farel@email.com", 'M');
        System.out.println(Rin);
        
        Book dummyBook = new Book("Algoritma dan Pemograman",Rin,98000,99);
        System.out.println(dummyBook);
        
        dummyBook.setPrice(120000);
        dummyBook.setQty(88);
        System.out.println("name is :"+ dummyBook.getName());
        System.out.println("price is :"+ dummyBook.getPrice());
        System.out.println("qty is :"+ dummyBook.getQty());
        System.out.println("Author is :"+ dummyBook.getAuthor());
        System.out.println("asuthor name is" + dummyBook.getAuthor().getName());
        System.out.println("asuthor name is" + dummyBook.getAuthor().getEmail());
        System.out.println("asuthor name is" + dummyBook.getAuthor().getGender());
          
     Book moreDummyBook = new Book("Java for more dummies", new Author("Peter Lee","peter@nowhere.com",'m'),19.99,8); 
     System.out.println(moreDummyBook);
    }
    
}
