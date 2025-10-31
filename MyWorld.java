import greenfoot.*;

public class MyWorld extends World
{
    public MyWorld() 
    {
        // PENTING: Panggil super() dengan dimensi yang masuk akal
        // Misalnya, 600x400 piksel, sehingga jendela bisa terlihat
        super(600, 400, 1); 
        
        // Langsung muat StartMenu saat MyWorld diinstansiasi
        Greenfoot.setWorld(new StartMenu());
        
        // Catatan: Jika ini masih tidak berfungsi, coba hapus kode setWorld
        // dari konstruktor MyWorld, dan panggil setWorld di method 'started()' 
        // atau 'act()' pertama kali MyWorld dijalankan.
    }
}