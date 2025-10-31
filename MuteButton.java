import greenfoot.*;

/**
 * Tombol Mute (v1.1 - FIXED)
 * - PERBAIKAN: Memperbaiki bug "incompatible types" (String vs GreenfootImage).
 * - Konstruktor sekarang men-skalakan gambar secara manual.
 * - Memanggil 'updateOriginalImage()' untuk memperbaiki bug hover.
 */
public class MuteButton extends Button // Mewarisi Button (untuk hover/klik)
{
    private GreenfootImage imageOn;  // Gambar "suara.png"
    private GreenfootImage imageOff; // Gambar "suaraberhenti.png"
    
    // Tentukan skala yang diinginkan (0.5 = setengah ukuran)
    private static final double BUTTON_SCALE = 0.5;

    public MuteButton()
    {
        // 1. Muat kedua gambar
        try {
            imageOn = new GreenfootImage("suara.png");
            imageOff = new GreenfootImage("suaramati.png");
        } catch (Exception e) {
            System.err.println("Gagal memuat aset tombol mute (suara.png / suaraberhenti.png)");
            // Fallback
            imageOn = new GreenfootImage("ON", 20, greenfoot.Color.GREEN, greenfoot.Color.BLACK);
            imageOff = new GreenfootImage("OFF", 20, greenfoot.Color.RED, greenfoot.Color.BLACK);
        }
        
        // 2. PERBAIKAN: Skalakan kedua gambar secara manual
        // (Kita tidak menggunakan super.setupImage() karena kita punya 2 gambar)
        int newWidth = (int)(imageOn.getWidth() * BUTTON_SCALE);
        int newHeight = (int)(imageOn.getHeight() * BUTTON_SCALE);
        
        imageOn.scale(newWidth, newHeight);
        imageOff.scale(newWidth, newHeight); // Asumsi ukurannya sama
        
        // 3. Atur gambar awal berdasarkan status MusicManager
        updateImage();
    }
    
    /**
     * Aksi yang dilakukan saat diklik:
     * Membalik status mute dan mengganti gambar.
     */
    @Override
    protected void performAction()
    {
        // Panggil metode toggleMute() (dari MusicManager v1.1)
        MusicManager.toggleMute();
        
        // Perbarui gambar tombol ini
        updateImage();
    }
    
    /**
     * Memeriksa status MusicManager dan mengatur gambar yang sesuai.
     */
    private void updateImage()
    {
        if (MusicManager.isMuted) {
            setImage(imageOff);
        } else {
            setImage(imageOn);
        }
        
        // PERBAIKAN (v1.1):
        // Beri tahu kelas Button (induk) apa gambar "original"
        // yang baru untuk efek hover.
        if (getWorld() != null) { // Pastikan sudah ada di dunia
            super.updateOriginalImage(getImage());
        }
    }
    
    /**
     * Override act() untuk mengaktifkan efek hover (opsional).
     * Hapus metode ini jika Anda TIDAK ingin tombol mute punya efek hover.
     */
    @Override
    public void act()
    {
        // Panggil act() dari induk (Button)
        // Ini akan menangani hover DAN klik (yang memanggil performAction)
        super.act();
    }
}

