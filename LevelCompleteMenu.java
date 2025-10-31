import greenfoot.*;

/**
 * World (Menu) baru yang muncul saat level selesai.
 * v1.6 - Extends BaseMenu. Menggunakan helper statis untuk BG dinamis.
 */
public class LevelCompleteMenu extends BaseMenu // <-- DIGANTI
{
    // Aset latar belakang yang berbeda
    private static final String BG_LEVEL_ASSET = "levelcomplete_level.png"; 
    private static final String BG_MAP_ASSET = "levelcomplete_map.png";   
    
    /**
     * Helper statis untuk menentukan BG sebelum memanggil super()
     */
    private static String getBackgroundAsset() {
        int completedLevelId = GameData.instance.lastLevelCompleted;
        boolean isLastLevelOfMap = (completedLevelId % 3 == 0);
        return isLastLevelOfMap ? BG_MAP_ASSET : BG_LEVEL_ASSET;
    }
    
    public LevelCompleteMenu()
    {    
        // 1. Panggil konstruktor BaseMenu DENGAN BG dinamis
        super("levelcomplete.png"); 
        
        // (Musik "Main.mp3" sudah diputar oleh super())

        // 2. Tambahkan Teks "Selamat"

        // --- Logika Tombol Dinamis ---
        int completedLevelId = GameData.instance.lastLevelCompleted;
        boolean isLastLevelOfMap = (completedLevelId % 3 == 0); 
        
        int centerX = MENU_WIDTH / 2; // Warisan dari BaseMenu
        int startY = 250;
        int spacingY = 90;

        // Tombol 1: Lanjut (Next)
        if (completedLevelId == 6) { 
            // Selesai Game
            GreenfootImage thanks = new GreenfootImage("Terima Kasih Telah Bermain!", 30, greenfoot.Color.WHITE, new greenfoot.Color(0,0,0,0));
            getBackground().drawImage(thanks, (MENU_WIDTH - thanks.getWidth())/2, startY);
        } else {
            // Tampilkan tombol "Lanjut"
            addObject(new NextLevelButton(isLastLevelOfMap), centerX, startY);
        }

        // Tombol 2: Kembali ke Map Menu (Tombol kustom, BUKAN addBackButton())
        addObject(new MapMenuButton("back.png"), centerX, startY + spacingY); 
    }
}

