import greenfoot.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

/**
 * Dungeon Level 1 (v1.6 - Refactored).
 * - PERBAIKAN: Metode 'spawnActor' dipindahkan ke BaseMap.
 * - 'spawnEnemies' dan 'spawnPotions' sekarang meng-override metode abstract
 * dari BaseMap.
 */
public class Dungeon_1 extends DungeonMap 
{
    // --- Konstanta Spesifik Dungeon ---
    private static final int MAP_WIDTH_TILES = 38;
    private static final int MAP_HEIGHT_TILES = 28;
    private final int safeTileX_Real = 10;
    private final int safeTileY_Real = 10;
    
    public Dungeon_1()
    {
        super(MAP_WIDTH_TILES, MAP_HEIGHT_TILES);    

        loadLayers();
        scaleWorldMap();    
        loadCollisionMap();
        setupPlayer();
        
        // Panggil metode abstract (yang sekarang di-override di bawah)
        spawnEnemies(); 
        spawnPotions(); 
        
        scrollToPlayer();
        
        // Muat Latar Depan _1
        Foreground foreground = new Foreground(MAP_WIDTH_TILES, MAP_HEIGHT_TILES, SCALE, "walls_1.png");
        addObject(foreground, VIEW_WIDTH / 2, VIEW_HEIGHT / 2);
        
        int mapRealWidth = MAP_WIDTH_TILES * TILE_SIZE * SCALE;
        int mapRealHeight = MAP_HEIGHT_TILES * TILE_SIZE * SCALE;
        foreground.setRealPosition(mapRealWidth / 2, mapRealHeight / 2);
        
        updateView();
    }
    
    private void setupPlayer() {
        try {
            player = new Player(SCALE); 
            int spawnX = (safeTileX_Real * TILE_SIZE * SCALE) + (TILE_SIZE * SCALE / 2);
            int spawnY = (safeTileY_Real * TILE_SIZE * SCALE) + (TILE_SIZE * SCALE / 2);
            player.setRealPosition(spawnX, spawnY);
            addObject(player, VIEW_WIDTH / 2, VIEW_HEIGHT / 2);
        } catch (Exception e) {
             System.err.println("Gagal membuat Player di Dungeon_1: " + e.getMessage());
        }
    }
    
    /**
     * Implementasi spesifik untuk Level 1
     */
    @Override
    protected void spawnEnemies() {
        if (player == null) return;

        int maxRealX = mapWidthTiles * TILE_SIZE * SCALE;
        int maxRealY = mapHeightTiles * TILE_SIZE * SCALE;
        
        // Spawn 2 Slime untuk Level 1
        for (int i = 0; i < 3; i++) {
            spawnActor(new Slime(), maxRealX, maxRealY); // <-- Menggunakan helper dari BaseMap
        }
    }
    
    /**
     * Implementasi spesifik untuk Level 1
     */
    @Override
    protected void spawnPotions() {
        if (player == null) return;
        int maxRealX = mapWidthTiles * TILE_SIZE * SCALE;
        int maxRealY = mapHeightTiles * TILE_SIZE * SCALE;
        
        // Spawn 1 Potion
        spawnActor(new Potion(), maxRealX, maxRealY); // <-- Menggunakan helper dari BaseMap
    }
    
    // 'spawnActor()' TELA DIHAPUS DARI SINI
    
    @Override
    protected String getCollisionCsvFile() {
        return "files/collision_1.csv"; 
    }

    @Override
    protected void loadLayers() {
        try {
            int mapPixelWidth = mapWidthTiles * TILE_SIZE;    
            int mapPixelHeight = mapHeightTiles * TILE_SIZE; 
            
            worldMap = new GreenfootImage(mapPixelWidth, mapPixelHeight);
            worldMap.setColor(greenfoot.Color.BLACK);   
            worldMap.fill(); 

            // Memuat lapisan BAWAH _1
            String[] layerFiles = {"floor_1.png", "objects_under"};
            
            for (String file : layerFiles) {
                try {
                    GreenfootImage layer = new GreenfootImage(file);
                    worldMap.drawImage(layer, 0, 0);  
                } catch (Exception innerEx) {
                    System.out.println("Catatan: Aset opsional '" + file + "' tidak ditemukan. Dilewati.");
                }
            }
        } catch (Exception e) {
            System.err.println("Layer image missing in Dungeon_1. Error: " + e.getMessage());
            worldMap = new GreenfootImage(mapWidthTiles * TILE_SIZE, mapHeightTiles * TILE_SIZE);
            worldMap.setColor(greenfoot.Color.RED);
            worldMap.fill();
        }
    }
}

