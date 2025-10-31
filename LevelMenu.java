import greenfoot.*;

/**
 * Level Menu (v2.9 - Extends BaseMenu).
 * - Sekarang extends BaseMenu (lebih bersih).
 * - Mendapat BackButton otomatis.
 */
public class LevelMenu extends BaseMenu // <-- DIGANTI
{
    /**
     * @param mapType "DUNGEON" atau "OVERWORLD"
     */
    public LevelMenu(String mapType)
    {    
        // 1. Panggil konstruktor BaseMenu (mengurus ukuran, musik, BG)
        super("levelmenu.png"); 
        
        // 2. Siapkan Tombol Level
        int centerX = MENU_WIDTH / 2; // Warisan dari BaseMenu
        int startY = 200;    
        int spacingY = 90;    

        // Logika untuk menampilkan tombol level yang benar
        if (mapType.equals("DUNGEON"))
        {
            // ID Internal: 1, 2, 3
            addObject(new Level1Button(1, new Dungeon_1()), centerX, startY);
            addObject(new Level2Button(2, new Dungeon_2()), centerX, startY + spacingY);
            addObject(new Level3Button(3, new Dungeon_3()), centerX, startY + (spacingY*2));
        }
        else if (mapType.equals("OVERWORLD"))
        {
            // ID Internal: 4, 5, 6
            addObject(new Level1Button(4, new Overworld_1()), centerX, startY);
            addObject(new Level2Button(5, new Overworld_2()), centerX, startY + spacingY);
            addObject(new Level3Button(6, new Overworld_3()), centerX, startY + (spacingY*2));
        }

        // 3. Tambahkan Tombol Kembali (ke MapMenu)
        // (Menggunakan metode dari BaseMenu)
        addBackButton(new MapMenu());
    }
}

