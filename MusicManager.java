import greenfoot.*;

/**
 * MusicManager (v1.1 - Mute Support)
 * Kelas statis untuk mengelola musik latar di seluruh game.
 * - BARU: Menambahkan boolean 'isMuted'
 * - BARU: Menambahkan metode 'toggleMute()'
 * - 'playMusic' sekarang memeriksa 'isMuted'
 */
public class MusicManager  
{
    private static GreenfootSound currentMusic;
    private static String currentMusicFile;
    
    // --- BARU (v1.1) ---
    public static boolean isMuted = false;
    // ---------------------

    /**
     * Memutar file musik. Jika musik yang diminta sudah diputar,
     * metode ini tidak akan melakukan apa-apa.
     * Jika musik baru diminta, musik lama akan dihentikan.
     *
     * @param filename Nama file (misal: "Main.mp3")
     * @param loop Apakah musik harus diulang
     */
    public static void playMusic(String filename, boolean loop)
    {
        // --- BARU (v1.1) ---
        // Jika game sedang dibisukan (muted), jangan putar musik apa pun.
        if (isMuted) {
            return;
        }
        // ---------------------
        
        // Jika musik yang sama sudah diputar, abaikan
        if (currentMusicFile != null && currentMusicFile.equals(filename) && currentMusic.isPlaying()) {
            return;
        }
        
        // Hentikan musik sebelumnya (jika ada)
        stopMusic();
        
        // Putar musik baru
        try {
            currentMusic = new GreenfootSound(filename);
            currentMusicFile = filename;
            if (loop) {
                currentMusic.playLoop();
            } else {
                currentMusic.play();
            }
        } catch (Exception e) {
            System.err.println("Error memutar musik: " + filename);
        }
    }

    /**
     * Menghentikan musik yang sedang diputar.
     */
    public static void stopMusic()
    {
        if (currentMusic != null) {
            currentMusic.stop();
            currentMusic = null;
            currentMusicFile = null;
        }
    }
    
    // --- METODE BARU (v1.1) ---
    
    /**
     * Membalik status mute (bisukan/nyalakan)
     * Dipanggil oleh MuteButton.
     */
    public static void toggleMute()
    {
        isMuted = !isMuted; // Balik status (false -> true, true -> false)
        
        if (isMuted) {
            // Jika BARU SAJA dibisukan
            stopMusic();
        } else {
            // Jika BARU SAJA dinyalakan
            // Putar musik menu sebagai default
            playMusic("Main.mp3", true);
        }
    }
}

