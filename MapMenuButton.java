import greenfoot.*;

/**
 * Tombol generik yang hanya mengarah kembali ke MapMenu.
 * Digunakan oleh LevelCompleteMenu.
 */
public class MapMenuButton extends Button 
{
    private GreenfootImage baseImage;
    
    /**
     * Membuat tombol menggunakan Teks.
     */
    public MapMenuButton(String text)
    {
        
        
        // Panggil addedToWorld agar 'Button' (induk) menyimpan gambar untuk hover
        super.setupImage("gotomap.png");
    }
    
    /**
     * Aksi yang dilakukan saat tombol diklik.
     */
    @Override
    protected void performAction()
    {
        // Selalu kembali ke MapMenu
        GameData.instance.saveCheckpoint(); // Simpan progres (jika ada level baru terbuka)
        Greenfoot.setWorld(new MapMenu());
    }
}
