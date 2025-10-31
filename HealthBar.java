import greenfoot.*;
// Menggunakan greenfoot.Color secara konsisten

/**
 * HealthBar adalah Actor UI yang menampilkan darah (health)
 * dari Actor lain (Player atau Enemy).
 * v1.1:
 * - Menambahkan 'owner' untuk melacak Player/Enemy.
 * - Menambahkan getOwnerRealX/Y() untuk memperbaiki bug scrolling di BaseMap.
 */
public class HealthBar extends Actor
{
    private GreenfootImage bar;
    private int maxHealth;
    private int currentHealth;
    private int barWidth;
    private int barHeight;
    
    private Actor owner; // <-- BARU: Untuk melacak pemilik (Player/Enemy)
    
    private greenfoot.Color healthyColor;
    private greenfoot.Color dangerColor;
    private greenfoot.Color backgroundColor = new greenfoot.Color(0, 0, 0, 150); // Hitam transparan
    private greenfoot.Color borderColor = new greenfoot.Color(0, 0, 0);

    /**
     * Konstruktor untuk HealthBar (Diperbarui).
     * @param owner Actor yang memiliki bilah darah ini (Player atau Enemy).
     * @param max Max health.
     * @param current Health saat ini.
     * @param width Lebar bar (piksel).
     * @param height Tinggi bar (piksel).
     * @param type "player" atau "enemy" (untuk pewarnaan).
     */
    public HealthBar(Actor owner, int max, int current, int width, int height, String type) {
        this.owner = owner; // <-- BARU: Simpan pemilik
        this.maxHealth = max;
        this.currentHealth = current;
        this.barWidth = width;
        this.barHeight = height;
        
        // Tentukan warna berdasarkan tipe
        if (type.equals("player")) {
            healthyColor = new greenfoot.Color(0, 255, 128); // Hijau cerah
            dangerColor = new greenfoot.Color(255, 255, 0);  // Kuning
        } else { // "enemy"
            healthyColor = new greenfoot.Color(255, 0, 0);   // Merah
            dangerColor = new greenfoot.Color(255, 128, 0);  // Oranye
        }
        
        bar = new GreenfootImage(barWidth + 2, barHeight + 2); // Tambah 2 untuk border
        setImage(bar);
        update(currentHealth); // Gambar bar untuk pertama kali
    }
    
    /**
     * Update tampilan HealthBar dengan nilai darah baru.
     * @param currentHealth Nilai darah saat ini.
     */
    public void update(int currentHealth) {
        this.currentHealth = currentHealth;
        if (currentHealth < 0) this.currentHealth = 0;

        bar.clear();
        
        // Gambar latar belakang (bar kosong)
        bar.setColor(backgroundColor);
        bar.fillRect(1, 1, barWidth, barHeight);
        
        // Hitung lebar bar darah
        double ratio = (double)this.currentHealth / (double)this.maxHealth;
        int healthWidth = (int)(ratio * barWidth);

        // Pilih warna berdasarkan sisa darah
        if (ratio < 0.3) {
            bar.setColor(dangerColor);
        } else {
            bar.setColor(healthyColor);
        }
        
        // Gambar bar darah
        bar.fillRect(1, 1, healthWidth, barHeight);
        
        // Gambar border
        bar.setColor(borderColor);
        bar.drawRect(0, 0, barWidth + 1, barHeight + 1);
        
        setImage(bar);
    }
    
    /**
     * Atur maxHealth baru (untuk Player Level Up).
     */
    public void setMaxHealth(int newMax) {
        this.maxHealth = newMax;
        update(this.currentHealth); // Gambar ulang
    }
    
    public void act() {
        // Posisinya di-update oleh BaseMap.updateActorPositions()
        // Tapi kita bisa membuatnya menempel di atas pemiliknya di sini
        // (Ini adalah alternatif jika BaseMap tidak menggesernya)
        // updatePosition();
    }
    
    // --- METODE BARU UNTUK MEMPERBAIKI BaseMap ---
    
    /**
     * Mengembalikan posisi X 'nyata' (RealX) dari pemilik bilah darah ini.
     * Dipanggil oleh BaseMap untuk scrolling.
     */
    public int getOwnerRealX() {
        if (owner == null) return 0;
        
        // Cek apakah pemiliknya adalah Player atau Enemy
        if (owner instanceof Player) {
            return ((Player) owner).getRealX();
        } else if (owner instanceof Enemy) {
            return ((Enemy) owner).getRealX();
        }
        return owner.getX(); // Fallback
    }

    /**
     * Mengembalikan posisi Y 'nyata' (RealY) dari pemilik bilah darah ini.
     * Dipanggil oleh BaseMap untuk scrolling.
     */
    public int getOwnerRealY() {
        if (owner == null) return 0;
        
        // Cek apakah pemiliknya adalah Player atau Enemy
        if (owner instanceof Player) {
            // Kita perlu offset Y agar bar di atas kepala
            return ((Player) owner).getRealY() - 30; // 30 piksel di atas
        } else if (owner instanceof Enemy) {
            return ((Enemy) owner).getRealY() - 30; // 30 piksel di atas
        }
        return owner.getY() - 30; // Fallback
    }
}

