import greenfoot.*;

/**
 * Tombol Kembali (v1.1)
 * PERUBAHAN: Tombol ini sekarang memanggil setupImage dengan 
 * skala kustom (/3) agar lebih kecil dari tombol lain.
 */
public class BackButton extends Button 
{
    private World returnWorld;
    
    // Skala kustom HANYA untuk BackButton ( / 3 )
    private static final double CUSTOM_SCALE = 0.33;

    /**
     * @param returnTo World yang akan dituju saat tombol ini diklik.
     */
    public BackButton(World returnTo)
    {
        this.returnWorld = returnTo;
        
        // Panggil metode setupImage BARU (v1.3)
        // dengan skala kustom
        super.setupImage("backbutton.png", CUSTOM_SCALE); 
    }
    
    /**
     * Aksi yang dilakukan saat diklik:
     * Kembali ke 'returnWorld' dan putar musik menu.
     */
    @Override
    protected void performAction()
    {
        if (returnWorld != null) {
            // Hentikan musik apa pun yang sedang diputar (misal, musik level)
            MusicManager.stopMusic();
            // Mulai ulang musik menu utama
            MusicManager.playMusic("Main.mp3", true);
            
            Greenfoot.setWorld(returnWorld);
        }
    }
}

