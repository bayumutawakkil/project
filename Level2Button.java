import greenfoot.*;

/**
 * Tombol Level 2 (v1.6 - FIXED).
 * - PERBAIKAN: Sekarang meng-override performAction() untuk mengatur
 * GameData.currentLevelActive dengan benar.
 */
public class Level2Button extends LevelButton 
{
    private int internalLevelId;
    
    /**
     * Helper statis untuk mengecek status 'lock' SEBELUM konstruktor super dipanggil.
     */
    private static boolean checkIfLocked(int internalLevelId) {
        return (GameData.instance.maxLevelUnlocked < internalLevelId);
    }
    
    /**
     * @param internalLevelId ID level di GameData (misal 2 untuk Lvl2 Dungeon)
     * @param destination World yang dituju (misal new Dungeon_2())
     */
    public Level2Button(int internalLevelId, World destination)
    {
        // Panggilan super() WAJIB menjadi baris pertama.
        super(
            "level2.png",                     // Arg 1: baseImageFile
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

