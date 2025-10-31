import greenfoot.*;

/**
 * World Menu Pengaturan (v1.4 - Added Mute Button).
 * - MEWARISI BaseMenu (lebih bersih).
 * - BARU: Menambahkan MuteButton.
 */
public class SettingsMenu extends BaseMenu // <-- Mewarisi BaseMenu
{
    private World previousWorld; 
    
    /**
     * @param returnTo World (halaman) sebelumnya yang memanggil menu ini.
     */
    public SettingsMenu(World returnTo)
    {    
        // 1. Panggil konstruktor BaseMenu
        // (Mengatur ukuran, musik, dan BG)
        super("settingsmenu.png"); 
        
        this.previousWorld = returnTo;

        // 2. Panggil metode 'addBackButton' dari BaseMenu
        // (Ini akan menempatkannya di kanan bawah)
        addBackButton(previousWorld);
        
        // 3. BARU: Tambahkan Tombol Mute
        // (Pastikan Anda memiliki MuteButton.java)
        // (Kita letakkan di sebelah kiri BackButton)
        int centerX = getWidth() / 2;
    int centerY = getHeight() / 2;
    addObject(new MuteButton(), centerX, centerY); // <-- DIPERBAIKI
    }
}

