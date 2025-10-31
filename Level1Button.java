import greenfoot.*;

/**
 * Tombol Level 1 (v1.6 - FIXED).
 * - PERBAIKAN: Sekarang meng-override performAction() untuk mengatur
 * GameData.currentLevelActive dengan benar.
 */
public class Level1Button extends LevelButton 
{
    private int internalLevelId;
    
    /**
     * Helper statis untuk mengecek status 'lock' SEBELUM konstruktor super dipanggil.
     */
    private static boolean checkIfLocked(int internalLevelId) {
        return (GameData.instance.maxLevelUnlocked < internalLevelId);
    }
    
    /**
     * @param internalLevelId ID level di GameData (misal 1 untuk Lvl1 Dungeon)
     * @param destination World yang dituju (misal new Dungeon_1())
     */
    public Level1Button(int internalLevelId, World destination)
    {
        // Panggilan super() WAJIB menjadi baris pertama.
        super(
            "level1.png",                     // Arg 1: baseImageFile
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

