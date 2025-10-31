import greenfoot.*;

/**
 * World Menu "Cara Bermain" (v1.0).
 * Mewarisi BaseMenu untuk konsistensi.
 */
public class HowToPlayMenu extends BaseMenu // Mewarisi BaseMenu
{
    private World previousWorld; // Menyimpan World sebelumnya
    
    /**
     * @param returnTo World (halaman) sebelumnya yang memanggil menu ini.
     */
    public HowToPlayMenu(World returnTo)
    {    
        // 1. Panggil konstruktor BaseMenu
        // (Mengatur ukuran, musik, dan BG "howtoplay.png")
        super("howtoplay.png"); 
        
        this.previousWorld = returnTo;

        // 2. Panggil metode 'addBackButton' dari BaseMenu
        // (Ini akan menempatkannya di kanan bawah)
        addBackButton(previousWorld);
        
        // 3. Tambahkan Teks/Gambar instruksi Anda di sini
        // Contoh:
    }
}
