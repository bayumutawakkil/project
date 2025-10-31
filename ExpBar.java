import greenfoot.*;

/**
 * ExpBar (v1.0)
 * Menampilkan bar EXP (Experience) di bawah HealthBar.
 * Dikelola oleh Player dan digeser (scroll) oleh BaseMap.
 */
public class ExpBar extends Actor
{
    private GreenfootImage bar;
    private int maxExp;
    private int currentExp;
    private int barWidth;
    private int barHeight;
    
    private Actor owner; 
    
    // Warna untuk EXP Bar
    private greenfoot.Color expColor = new greenfoot.Color(0, 191, 255); // Biru Cerah
    private greenfoot.Color backgroundColor = new greenfoot.Color(0, 0, 0, 150);
    private greenfoot.Color borderColor = new greenfoot.Color(0, 0, 0);

    /**
     * @param owner Actor yang memiliki bilah ini (Player)
     * @param max Max EXP (expToNextLevel)
     * @param current EXP saat ini
     * @param width Lebar bar
     * @param height Tinggi bar
     */
    public ExpBar(Actor owner, int max, int current, int width, int height) {
        this.owner = owner;
        this.maxExp = max > 0 ? max : 1; // Hindari pembagian dengan nol
        this.currentExp = current;
        this.barWidth = width;
        this.barHeight = height;
        
        bar = new GreenfootImage(barWidth + 2, barHeight + 2);
        setImage(bar);
        update(current, max); // Gambar bar untuk pertama kali
    }
    
    /**
     * Update tampilan ExpBar dengan nilai baru.
     * @param current Exp saat ini
     * @param max Exp max (expToNextLevel)
     */
    public void update(int current, int max) {
        this.currentExp = current;
        this.maxExp = max > 0 ? max : 1; // Hindari pembagian dengan nol

        bar.clear();
        
        // Gambar latar belakang
        bar.setColor(backgroundColor);
        bar.fillRect(1, 1, barWidth, barHeight);
        
        // Hitung lebar bar
        double ratio = (double)this.currentExp / (double)this.maxExp;
        int expWidth = (int)(ratio * barWidth);

        // Gambar bar EXP
        bar.setColor(expColor);
        bar.fillRect(1, 1, expWidth, barHeight);
        
        // Gambar border
        bar.setColor(borderColor);
        bar.drawRect(0, 0, barWidth + 1, barHeight + 1);
        
        setImage(bar);
    }
    
    // --- Metode yang dibutuhkan oleh BaseMap (Scrolling) ---
    
    public int getOwnerRealX() {
        if (owner == null) return 0;
        
        if (owner instanceof Player) {
            return ((Player) owner).getRealX();
        }
        return owner.getX(); // Fallback
    }

    public int getOwnerRealY() {
        if (owner == null) return 0;
        
        if (owner instanceof Player) {
            // Posisi Y sedikit di Bawah HealthBar
            // (HealthBar di -30, ExpBar di -24)
            return ((Player) owner).getRealY() - 24; 
        }
        return owner.getY() - 24; // Fallback
    }
}
