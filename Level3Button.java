import greenfoot.*;

/**
 * Tombol Level 3 (v1.6 - FIXED).
 * - PERBAIKAN: Sekarang meng-override performAction() untuk mengatur
 * GameData.currentLevelActive dengan benar.
 */
public class Level3Button extends LevelButton 
{
    private int internalLevelId;
    
    /**
     * Helper statis untuk mengecek status 'lock' SEBELUM konstruktor super dipanggil.
     */
    private static boolean checkIfLocked(int internalLevelId) {
        return (GameData.instance.maxLevelUnlocked < internalLevelId);
    }
    
    /**
     * @param internalLevelId ID level di GameData (misal 3 untuk Lvl3 Dungeon)
     * @param destination World yang dituju (misal new Dungeon_3())
     */
    public Level3Button(int internalLevelId, World destination)
    {
        // Panggilan super() WAJIB menjadi baris pertama.
        super(
            "level3.png",                     // Arg 1: baseImageFile
            checkIfLocked(internalLevelId),   // Arg 2: isLocked
            destination                       // Arg 3: destination
        );
        
        // Setelah super() dipanggil, kita bisa mengatur variabel internal
        this.internalLevelId = internalLevelId;
    }
    
    /**
     * PERBAIKAN: Override performAction() dari LevelButton (induk).
     * Kita tambahkan 1 baris logika: mengatur level aktif.
     */
    @Override
    protected void performAction()
    {
        // Beri tahu GameData bahwa level ini sekarang aktif
        GameData.instance.currentLevelActive = this.internalLevelId;
        
        // Panggil logika asli dari LevelButton (simpan checkpoint & pindah world)
        super.performAction();
    }
}

