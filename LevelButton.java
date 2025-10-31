import greenfoot.*;
import greenfoot.Color;
// import java.awt.Font; // Tidak digunakan di file ini

/**
 * Tombol Level (v1.7 - FIXED).
 * - PERBAIKAN: Menghapus panggilan super.addedToWorld() dari konstruktor.
 * - Logika scaling (/2) tetap di sini.
 * - Induk untuk tombol yang memuat gambar ("level1.png", dll.)
 * - Menangani logika 'terkunci' dan 'hover' secara otomatis.
 */
public class LevelButton extends Button 
{
    protected World destinationWorld; // Dilindungi agar subclass bisa akses
    protected boolean isLocked;

    // Gambar disimpan untuk diwarisi oleh 'act'
    private GreenfootImage baseImage;
    // private GreenfootImage hoverImage; // Ditangani oleh Button.java (induk)
    
    /**
     * Konstruktor baru menggunakan file gambar.
     */
    public LevelButton(String baseImageFile, boolean isLocked, World destination)
    {
        this.destinationWorld = destination;
        this.isLocked = isLocked;

        if (isLocked) {
            this.destinationWorld = null; 
        }

        try {
            // 1. Muat gambar dasar
            baseImage = new GreenfootImage(baseImageFile);
            
            // --- Logika Scaling tetap di sini ---
            // 2. Skalakan gambar dasar menjadi setengah ukuran
            int originalW = baseImage.getWidth();
            int originalH = baseImage.getHeight();
            baseImage.scale(originalW / 2, originalH / 2);
            // ------------------------------------
            
            // 3. Buat gambar terkunci DARI baseImage yang sudah di-scale
            GreenfootImage lockedImage = new GreenfootImage(baseImage); // Salin dari baseImage
            lockedImage.setTransparency(100); 

            // 4. Atur gambar awal
            if (isLocked) {
                setImage(lockedImage);
            } else {
                setImage(baseImage); // Gunakan baseImage yang sudah di-scale
            }

        } catch (Exception e) {
            System.err.println("Error memuat gambar tombol: " + baseImageFile);
            // PERBAIKAN: Menggunakan greenfoot.Color secara eksplisit
            baseImage = new GreenfootImage("GAMBAR HILANG", 12, greenfoot.Color.BLACK, greenfoot.Color.RED);
            setImage(baseImage);
        }
        
        // --- PERBAIKAN v1.7: Panggilan ini DIHAPUS ---
        // Panggilan super.addedToWorld() tidak boleh ada di konstruktor.
        // Greenfoot akan memanggilnya secara otomatis setelah addObject().
        // super.addedToWorld(getWorld()); // <-- DIHAPUS
        // -------------------------------------------
    }

    public void act() 
    {
        if (isLocked) {
            // Jika terkunci, jangan panggil super.act() (non-aktifkan hover/klik)
            return; 
        }
        
        // Panggil act() dari parent (Button.java) untuk menangani hover/klik
        super.act(); 
    }
    
    /**
     * Aksi yang dilakukan saat tombol diklik (dari parent Button).
     */
    @Override
    protected void performAction()
    {
        if (destinationWorld != null) {
            GameData.instance.saveCheckpoint();
            Greenfoot.setWorld(destinationWorld);
        }
    }
}

