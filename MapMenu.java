import greenfoot.*;

/**
 * Map Menu (v1.3 - Extends BaseMenu).
 * - Sekarang extends BaseMenu (lebih bersih).
 * - Mendapat BackButton otomatis.
 */
public class MapMenu extends BaseMenu // <-- DIGANTI
{
    public MapMenu()
    {    
        // 1. Panggil konstruktor BaseMenu (mengurus ukuran, musik, BG)
        super("mapmenu.png"); // (Ganti jika nama aset beda)

        // 2. LOGIKA RESET (Unik untuk MapMenu)
        if (GameData.requestFullReset) {
            GameData.instance.resetToDefault();
        }
        GameData.requestFullReset = false;
        // --------------------

        // --- Tombol Pilihan Peta ---
        int centerX = MENU_WIDTH / 2; // Warisan dari BaseMenu
        int startY = 220;
        int spacingY = 90;

        // Tombol 1: Dungeon
        addObject(new DungeonButton(), centerX, startY);
        
        // Tombol 2: Overworld
        addObject(new OverworldButton(), centerX, startY + spacingY);
        
        // 3. Tambahkan Tombol Kembali (ke StartMenu)
        // (Menggunakan metode dari BaseMenu)
        addBackButton(new StartMenu());
    }
}

