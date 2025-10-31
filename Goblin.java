import greenfoot.*;
import java.util.List; // Import List (digunakan oleh getWorld().getObjects())

/**
 * Goblin adalah musuh yang lebih kuat.
 * v1.6:
 * - Menambahkan 'getScaleForLevel()' untuk Boss (Level 3).
 * - Ukuran Goblin Level 3 sekarang 2x lipat (skala 4).
 */
public class Goblin extends Enemy
{
    // --- Konstanta AI ---
    private static final int DETECTION_RADIUS = 350; // Jarak deteksi player (pixel)
    private static final int ATTACK_RADIUS = 50;     // Jarak serangan (pixel)
    
    private int attackCooldown = 0;
    private final int ATTACK_DELAY = 90; // Waktu tunggu antar serangan (frames)

    // --- Helper Statis ---
    
    /**
     * Mengambil level aset (1, 2, atau 3) berdasarkan level game saat ini.
     */
    private static int getAssetLevel() {
        int internalLevelId = GameData.instance.currentLevelActive;
        if (internalLevelId <= 0) internalLevelId = 1; // Pengaman
        return ((internalLevelId - 1) % 3) + 1;
    }
    
    /**
     * Mengembalikan Max Health berdasarkan level aset.
     */
    private static int getMaxHealthForLevel(int level) {
        // Statistik Goblin (lebih kuat dari Slime)
        switch (level) {
            case 1: return 45; // Lvl 1
            case 2: return 60; // Lvl 2
            case 3: return 80; // Lvl 3
            default: return 45;
        }
    }
    
    /**
     * Mengembalikan Attack Damage berdasarkan level aset.
     */
    private static int getAttackForLevel(int level) {
        // Statistik Goblin
        switch (level) {
            case 1: return 8;  // Lvl 1
            case 2: return 12; // Lvl 2
            case 3: return 16; // Lvl 3
            default: return 8;
        }
    }
    
    /**
     * Mengembalikan EXP Reward berdasarkan level aset.
     */
    private static int getExpRewardForLevel(int level) {
        // Statistik Goblin
        switch (level) {
            case 1: return 25; // Lvl 1
            case 2: return 40; // Lvl 2
            case 3: return 60; // Lvl 3
            default: return 25;
        }
    }
    
    /**
     * BARU (v1.6): Mengembalikan Skala berdasarkan level aset.
     */
    private static int getScaleForLevel(int level) {
        switch (level) {
            case 1: return 2; // Skala normal
            case 2: return 2; // Skala normal
            case 3: return 4; // Skala BOS (2x lipat)
            default: return 2;
        }
    }
    
    // ----------------------------

    /**
     * Konstruktor Goblin (v1.6 - FIXED)
     * Panggilan 'super()' sekarang menggunakan getScaleForLevel().
     */
    public Goblin()
    {
        // --- PERBAIKAN v1.6 ---
        // Panggil super() SEKARANG, dan hitung level di dalamnya.
        super(
            getMaxHealthForLevel(getAssetLevel()),    // maxHealth
            getMaxHealthForLevel(getAssetLevel()),    // health (selalu penuh)
            getExpRewardForLevel(getAssetLevel()),    // expReward
            getAttackForLevel(getAssetLevel()),       // attackDamage
            getScaleForLevel(getAssetLevel())         // scale (DINAMIS)
        );
        // --------------------
        
        // Setelah super() selesai, kita bisa panggil initializeAnimations
        // Kita hitung lagi levelnya di sini (ini tidak bisa dihindari)
        initializeAnimations("goblin", getAssetLevel());
    }

    /**
     * Logika utama Goblin per frame.
     */
    public void act()
    {
        // Panggil act() dari Enemy (animasi, healthbar, cek kematian)
        super.act();
        
        // Jika sudah mati atau dihapus, jangan jalankan AI
        if (getWorld() == null || dead) return;
        
        // Cooldown serangan
        if (attackCooldown > 0) {
            attackCooldown--;
        }

        // Jalankan Logika AI
        performAI();
    }
    
    /**
     * Logika AI untuk Goblin (mengejar dan menyerang).
     */
    private void performAI() {
        // Jangan lakukan AI jika sedang menyerang (animasi) atau terluka
        if (attacking || hurt) {
            moving = false;
            return; 
        }
            
        // Cari Player
        // (Pastikan hanya ada 1 player di dunia)
        java.util.List<Player> players = getWorld().getObjects(Player.class);
        if (players.isEmpty() || !players.get(0).isAlive()) {
            moving = false; // Player tidak ada atau mati, diam
            return;
        }
        Player player = players.get(0);

        // Hitung jarak ke Player (menggunakan koordinat Real World)
        double distance = Math.sqrt(
            Math.pow(player.getRealX() - this.realX, 2) +
            Math.pow(player.getRealY() - this.realY, 2)
        );

        if (distance <= ATTACK_RADIUS) {
            // Jarak dekat: Serang Player
            moving = false;
            if (attackCooldown == 0) {
                attack(player);
            }
        } else if (distance <= DETECTION_RADIUS) {
            // Jarak menengah: Kejar Player
            moveToPlayer(player);
        } else {
            // Jarak jauh: Diam
            moving = false;
        }
    }

    /**
     * Logika untuk menyerang Player.
     */
    private void attack(Player player) {
        attacking = true; // Memulai animasi serangan (diatur di Enemy.animate)
        animIndex = 0;
        attackCooldown = ATTACK_DELAY; // Set cooldown
        
        // Gunakan 'attackDamage' yang diwarisi (sudah diatur di konstruktor)
        player.takeDamage(this.attackDamage);
    }

    /**
     * Logika untuk bergerak menuju Player.
     */
    private void moveToPlayer(Player player) {
        moving = true;
        int dx = 0;
        int dy = 0;

        // Tentukan arah X
        if (this.realX < player.getRealX()) { dx = speed; }
        else if (this.realX > player.getRealX()) { dx = -speed; }
        
        // Tentukan arah Y
        if (this.realY < player.getRealY()) { dy = speed; }
        else if (this.realY > player.getRealY()) { dy = -speed; }
        
        // Tentukan arah animasi (prioritaskan horizontal untuk sprite 4 arah)
        if (dx > 0) direction = 2; // Kanan
        else if (dx < 0) direction = 1; // Kiri
        else if (dy > 0) direction = 0; // Bawah
        else if (dy < 0) direction = 3; // Atas

        // Cek collision sebelum bergerak
        BaseMap map = (BaseMap) getWorld();
        if (map == null) return; // Pengaman
        
        int newX = realX + dx;
        int newY = realY + dy;

        // Cek tabrakan terpisah untuk X dan Y (sliding di dinding)
        if (!map.isCollisionAt(newX, realY)) realX = newX;
        if (!map.isCollisionAt(realX, newY)) realY = newY;
    }
}

