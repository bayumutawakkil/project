import greenfoot.*;
import java.util.List;

/**
 * Kelas dasar untuk semua tombol di game. (v1.4)
 * - PERUBAHAN: Menambahkan 'updateOriginalImage()' untuk MuteButton.
 * - Menggunakan 'double' untuk 'scaleFactor' (0.5 = 1/2, 0.33 = 1/3).
 */
public abstract class Button extends Actor
{
    // Untuk efek perbesaran
    private GreenfootImage originalImage;
    private int originalWidth;
    private int originalHeight;
    private boolean isHovering = false;
    
    private static final double HOVER_SCALE = 1.1; 
    
    public Button() {
    }
    
    /**
     * Metode setupImage (Skala Default / 2).
     */
    protected void setupImage(String baseImageFile) {
        // Panggil metode kustom dengan skala default 0.5 (setengah ukuran)
        setupImage(baseImageFile, 0.5); 
    }
    
    /**
     * Metode setupImage (Skala Kustom).
     * @param baseImageFile Nama file aset.
     * @param scaleFactor Faktor skala (misal: 0.5 untuk 1/2, 0.33 untuk 1/3).
     */
    protected void setupImage(String baseImageFile, double scaleFactor) {
        try {
            GreenfootImage buttonImage = new GreenfootImage(baseImageFile);
            
            // Logika scaling (menggunakan double)
            int originalW = buttonImage.getWidth();
            int originalH = buttonImage.getHeight();
            int newWidth = (int)(originalW * scaleFactor); 
            int newHeight = (int)(originalH * scaleFactor); 
            buttonImage.scale(newWidth, newHeight);
            
            setImage(buttonImage);
            
        } catch (Exception e) {
            System.err.println("Gagal memuat gambar tombol: " + baseImageFile);
            setImage(new GreenfootImage("ASET HILANG", 12, greenfoot.Color.BLACK, greenfoot.Color.RED));
        }
    }
    
    /**
     * BARU (v1.4): Metode helper untuk MuteButton.
     * Mengizinkan MuteButton memperbarui gambar 'original'
     * saat beralih antara ON dan OFF.
     */
    protected void updateOriginalImage(GreenfootImage newOriginal) {
        this.originalImage = new GreenfootImage(newOriginal); // Salin gambar baru
        this.originalWidth = originalImage.getWidth();
        this.originalHeight = originalImage.getHeight();
        this.isHovering = false; // Reset status hover
    }
    
    @Override
    public void addedToWorld(World world) {
        // Simpan gambar (yang sudah di-scale) untuk efek hover
        if (getImage() != null && originalImage == null) { 
            originalImage = new GreenfootImage(getImage()); 
            originalWidth = originalImage.getWidth();
            originalHeight = originalImage.getHeight();
        }
    }
    
    public void act()
    {
        handleHoverEffects(); // Panggil method untuk menangani efek hover (hanya skala)
        
        // Cek apakah mouse diklik pada aktor ini
        if (Greenfoot.mouseClicked(this))
        {
            performAction();
        }
    }
    
    /**
     * Mengelola efek skala saat mouse hover.
     */
    private void handleHoverEffects()
    {
        boolean mouseIsOver = false;
        MouseInfo mi = Greenfoot.getMouseInfo();
        
        if (mi != null && getWorld() != null) {
            List actorsAtMouse = getWorld().getObjectsAt(mi.getX(), mi.getY(), null);
            
            if (actorsAtMouse.contains(this)) {
                mouseIsOver = true;
            }
        }
        
        if (mouseIsOver && !isHovering) { // Mouse baru saja masuk
            if (originalImage != null) {
                int newWidth = (int) (originalWidth * HOVER_SCALE);
                int newHeight = (int) (originalHeight * HOVER_SCALE);
                GreenfootImage scaledImage = new GreenfootImage(originalImage);
                scaledImage.scale(newWidth, newHeight);
                setImage(scaledImage);
            }
            isHovering = true;
        } 
        else if (!mouseIsOver && isHovering) { // Mouse baru saja keluar
            if (originalImage != null) {
                setImage(originalImage); // Kembalikan ke gambar asli
            }
            isHovering = false;
        }
    }
    
    /**
     * Setiap subclass Button harus menentukan aksi spesifiknya.
     */
    protected abstract void performAction();
    
    
    public void onRemove()
    {
        // Kosong
    }
}

