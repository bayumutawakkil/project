import greenfoot.*;

/**
 * Superclass (Induk) ABSTRAK untuk semua World menu.
 * Mengurus ukuran World, musik menu, dan penempatan BackButton.
 */
public abstract class BaseMenu extends World
{
    // Ukuran default untuk semua menu
    public static final int MENU_WIDTH = 960;
    public static final int MENU_HEIGHT = 540;
    
    /**
     * Konstruktor dasar untuk semua menu.
     * @param bgImageName Nama file gambar latar belakang (misal: "settings_bg.png")
     */
    public BaseMenu(String bgImageName)
    {    
        super(MENU_WIDTH, MENU_HEIGHT, 1); 
        
        // 1. Selalu putar musik menu
        MusicManager.playMusic("Main.mp3", true);
        
        // 2. Siapkan latar belakang
        setupBackground(bgImageName);
    }
    
    /**
     * Helper untuk memuat dan menskalakan gambar latar belakang.
     */
    protected void setupBackground(String bgImageName) {
        try {
            GreenfootImage bg = new GreenfootImage(bgImageName);
            bg.scale(MENU_WIDTH, MENU_HEIGHT);
            setBackground(bg);
        } catch (Exception e) {
            System.err.println("Gagal memuat BG: " + bgImageName);
            getBackground().setColor(greenfoot.Color.BLACK);
            getBackground().fill();
        }
    }
    
    /**
     * PERMINTAAN ANDA:
     * Metode ini menambahkan BackButton di pojok kanan bawah
     * (dengan padding 80x60).
     */
    protected void addBackButton(World returnTo) {
        int xPos = getWidth() - 150;  // 80px padding dari kanan
        int yPos = getHeight() - 60; // 60px padding dari bawah
        
        // Asumsi Anda memiliki BackButton.java (v1.0)
        addObject(new BackButton(returnTo), xPos, yPos);
    }
}
