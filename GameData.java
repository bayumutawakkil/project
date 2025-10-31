import greenfoot.*;

/**
 * Game Data (v1.8 - Critical Fix)
 * - PERBAIKAN: loadCheckpoint() sekarang juga me-reset playerExp.
 */
public class GameData
{
    public static GameData instance = new GameData();
    
    // Status Reset
    public static boolean requestFullReset = true; // Mulai dengan true
    
    // Status Player
    public int playerLevel;
    public int playerExp;
    public int playerMaxHealth;
    public int playerCurrentHealth;
    public int playerAttack;
    
    // Status Checkpoint (v1.1)
    private int checkpointExp;
    private int checkpointHealth;
    
    // Status Progres
    public int maxLevelUnlocked;
    
    // --- BARU (v1.2) ---
    // Menyimpan ID level yang sedang dimainkan (misal: 1 untuk Dungeon_1)
    public int currentLevelActive = 0;
    // Menyimpan ID level yang baru saja diselesaikan
    public int lastLevelCompleted = 0;
    // ------------------
    
    private GameData()
    {
        resetToDefault();
    }
    
    /**
     * Reset penuh, kembali ke awal permainan.
     */
    public void resetToDefault()
    {
        System.out.println("GameData: Melakukan RESET PENUH.");
        playerLevel = 1;
        playerExp = 0;
        playerMaxHealth = 100;
        playerCurrentHealth = 100;
        playerAttack = 10;
        
        maxLevelUnlocked = 1; // Hanya Level 1 (Dungeon_1) yang terbuka
        
        currentLevelActive = 0;
        lastLevelCompleted = 0;
        
        saveCheckpoint(); // Checkpoint awal = stats awal
    }

    /**
     * Menyimpan status Player saat ini sebagai checkpoint.
     * Dipanggil sebelum memasuki level baru.
     */
    public void saveCheckpoint()
    {
        // --- PERBAIKAN v1.8 ---
        // Simpan EXP saat ini SEBELUM masuk level.
        checkpointExp = this.playerExp; 
        // ---------------------
        
        // Cek apakah level yang akan kita mainkan adalah LEVEL PERTAMA DARI MAP BARU.
        // Level terakhir Dungeon = 3. Level terakhir Overworld = 6.
        // Kita reset HP penuh jika level sebelumnya adalah Lvl 3 (ID 3) atau Lvl 6 (ID 6).
        boolean isMapTransition = (currentLevelActive % 3 == 0); // true untuk ID 3, 6, 9, dll.
        
        if (isMapTransition && currentLevelActive > 0) {
            // --- PERBAIKAN v1.4 (RESET HP MAP BARU) ---
            // Simpan HP MAKSIMUM.
            checkpointHealth = this.playerMaxHealth;
            this.playerCurrentHealth = this.playerMaxHealth;
            System.out.println("GameData: Checkpoint disimpan (Map Transition - HP Penuh).");
            // ------------------------------------------
        } else {
            // --- KASUS NORMAL (Reset ke Level Selanjutnya) ---
            // Simpan HP saat ini.
            checkpointHealth = this.playerCurrentHealth;
            System.out.println("GameData: Checkpoint disimpan (HP Tersisa: " + checkpointHealth + ").");
        }
    }
    
    /**
     * Mengembalikan status Player ke checkpoint terakhir (saat mati).
     */
    public void loadCheckpoint()
    {
        // --- PERBAIKAN v1.8 (BUG UTAMA) ---
        // Kita HARUS me-reset EXP kembali ke nilai
        // saat checkpoint disimpan.
        this.playerExp = this.checkpointExp;
        // --------------------------------
        
        this.playerCurrentHealth = this.checkpointHealth; // Kembalikan HP (bisa penuh atau tersisa)
        System.out.println("GameData: Checkpoint dimuat (HP: " + playerCurrentHealth + ")");
    }
    
    // --- METODE HELPER BARU (v1.2) ---
    
    /**
     * Mengembalikan World baru berdasarkan ID level internal.
     * Dibutuhkan oleh LevelCompleteMenu.
     */
    public World getWorldById(int levelId)
    {
        // (Pastikan Anda memiliki semua kelas ini)
        switch (levelId)
        {
            case 1: return new Dungeon_1();
            case 2: return new Dungeon_2(); // Asumsi ada Dungeon_2.java
            case 3: return new Dungeon_3(); // Asumsi ada Dungeon_3.java
            case 4: return new Overworld_1();
            case 5: return new Overworld_2(); // Asumsi ada Overworld_2.java
            case 6: return new Overworld_3(); // Asumsi ada Overworld_3.java
            default:
                System.out.println("GameData Error: Tidak ada World untuk ID " + levelId);
                return new MapMenu(); // Kembali ke MapMenu jika ID tidak valid
        }
    }
}

