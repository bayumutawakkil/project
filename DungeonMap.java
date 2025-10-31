import greenfoot.*;

/**
 * Kelas induk abstrak untuk SEMUA level Dungeon.
 * Tugas utamanya adalah memutar musik Dungeon.
 */
public abstract class DungeonMap extends BaseMap {

    public DungeonMap(int mapWidth, int mapHeight) {
        super(mapWidth, mapHeight);
        
        //--- LOGIKA MUSIK LEVEL ---
        // Saat ini dipanggil, MusicManager akan OTOMATIS
        // menghentikan "Main.mp3" (dari menu)
        // dan memutar "dungeon_music.mp3"
        // -------------------------
    }
}

