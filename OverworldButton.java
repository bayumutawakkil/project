import greenfoot.*;

/**
 * Tombol untuk memilih Peta Overworld. (v1.3 - FIXED)
 * - Memperbaiki error "cannot find symbol"
 * - Menggunakan setupImage() dengan nama file yang benar.
 */
public class OverworldButton extends Button // Asumsi extends Button
{
    private boolean isLocked;
    
    public OverworldButton()
    {
        // 1. Panggil setupImage() dari induk (Gunakan "overworld.png", BUKAN "startbutton.png")
        super.setupImage("overworld.png"); 
        
        // 2. Cek apakah terkunci
        isLocked = (GameData.instance.maxLevelUnlocked < 4);
        
        // 3. Terapkan efek transparan jika terkunci
        if (isLocked) {
            // PERBAIKAN: Panggil getImage() untuk mendapatkan gambar
            // yang baru saja di-set oleh setupImage(), LALU atur transparansinya.
            if (getImage() != null) {
                getImage().setTransparency(100); // Buat transparan jika terkunci
            }
        }
        
        // 4. (PENTING) Simpan ulang gambar (yang mungkin transparan)
        //    ke 'originalImage' di kelas Button agar efek hover tidak
        //    menghilangkan transparansi.
        //    Kita panggil 'addedToWorld' secara manual di sini.
        super.addedToWorld(getWorld()); 
    }
    
    /**
     * PERBAIKAN (v1.1):
     * Metode act() ini menimpa metode act() dari kelas Button.
     */
    @Override
    public void act()
    {
        // 1. Jika terkunci, JANGAN LAKUKAN APA-APA.
        if (isLocked) {
            return;
        }
        
        // 2. Jika tidak terkunci, jalankan logika 'act()' normal
        super.act();
    }
    
    @Override
    protected void performAction()
    {
        // Arahkan ke LevelMenu, kirim "OVERWORLD"
        Greenfoot.setWorld(new LevelMenu("OVERWORLD"));
    }
    
    
}

