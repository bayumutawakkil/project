import greenfoot.*;

/**
 * Next Level Button (v1.5 - Safer Transition)
 * Tombol ini menangani logika kompleks untuk berpindah ke level berikutnya,
 * atau kembali ke MapMenu jika itu adalah level terakhir dari sebuah map.
 * * v1.5: Menambahkan try-catch untuk mencegah crash jika World berikutnya
 * (misal, Dungeon_2) gagal dimuat (misal, karena aset hilang),
 * dan kembali ke MapMenu sebagai fallback.
 */
public class NextLevelButton extends Button // Pastikan extends Button
{
    private World destinationWorld;
    private boolean goToMapMenu;
    
    /**
     * @param isLastLevelOfMap true jika level yang baru saja selesai adalah level terakhir di map
     */
    public NextLevelButton(boolean isLastLevelOfMap)
    {
        super.setupImage("next.png");
    }

    /**
     * Aksi yang dilakukan saat tombol diklik.
     */
    @Override
    protected void performAction()
    {
        // Hentikan musik menu sebelum pindah
        MusicManager.stopMusic();

        if (goToMapMenu) {
            // KASUS 1: Selesai Level 3 atau 6. Kembali ke MapMenu.
            Greenfoot.setWorld(new MapMenu());
        } else {
            // KASUS 2: Selesai Level 1, 2, 4, atau 5. Lanjut ke level berikutnya.
            
            World nextWorld = null;
            int nextLevelId = 0;
            
            try {
                // 1. Hitung ID level berikutnya
                nextLevelId = GameData.instance.lastLevelCompleted + 1;
                
                // 2. Beri tahu GameData level mana yang akan aktif
                GameData.instance.currentLevelActive = nextLevelId;
                
                // 3. Simpan checkpoint (HP Penuh) SEBELUM masuk level baru
                GameData.instance.saveCheckpoint();
                
                // 4. Minta GameData untuk membuat World baru
                nextWorld = GameData.instance.getWorldById(nextLevelId);
                
                // 5. Pindah ke World baru
                Greenfoot.setWorld(nextWorld);
                
            } catch (Exception e) {
                // --- PENCEGAHAN CRASH ---
                // Ini terjadi jika new Dungeon_2() gagal (misal: aset floor_2.png hilang)
                System.err.println("NextLevelButton: GAGAL memuat World untuk ID " + nextLevelId + ". Error: " + e.getMessage());
                e.printStackTrace();
                
                // Fallback: Kembalikan ke MapMenu agar game tidak macet
                Greenfoot.setWorld(new MapMenu());
            }
        }
    }
}

