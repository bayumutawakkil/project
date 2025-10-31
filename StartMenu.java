import greenfoot.*;

/**
 * World yang berfungsi sebagai Start Menu game.
 * v1.4 (Reset FIX):
 * - PERBAIKAN KRUSIAL: Konstruktor ini sekarang mengatur
 * GameData.requestFullReset = true;
 * Ini adalah satu-satunya cara untuk mendeteksi tombol "Reset" Greenfoot.
 */
public class StartMenu extends BaseMenu 
{
    private static final int BUTTON_Y_OFFSET = 80;    
    
    public StartMenu()
    {    
        // 1. Panggil konstruktor BaseMenu
        // Ini akan otomatis:
        // - Mengatur ukuran ke 960x540
        // - Memutar "Main.mp3"
        // - Memuat dan menskalakan "startmenu.png"
        super("startmenu.png"); 
        
        // --- PERBAIKAN RESET (Request 2) ---
        // Saat StartMenu dibuat (setelah "Reset"),
        // kita atur flag ini ke true.
        GameData.requestFullReset = true;
        // -----------------------------------
        
        // 2. Siapkan tombol-tombol
        prepare();
    }
    
    /**
     * Menyiapkan objek-objek awal (tombol) di menu.
     */
    private void prepare()
    {
        int centerX = getWidth() / 2;
        int startButtonY = 320;    
        
        // --- Tombol Start ---
        // (Pastikan Anda memiliki StartButton.java)
        addObject(new StartButton(), centerX, startButtonY); 
        
        // --- Tombol Settings ---
        // (Pastikan Anda memiliki SettingsButton.java)
        // Kita berikan 'this' (StartMenu) agar SettingsMenu tahu ke mana harus kembali.
        int settingsButtonY = startButtonY + BUTTON_Y_OFFSET;
        addObject(new SettingsButton(), centerX, settingsButtonY);
    }
}

