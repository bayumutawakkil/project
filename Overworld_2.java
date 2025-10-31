import greenfoot.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

/**
 * Overworld Level 2 (v1.4 - Refactored).
 * - Konsisten dengan arsitektur BaseMap (v1.8).
 */
public class Overworld_2 extends OverworldMap 
{
    // --- Konstanta Spesifik Overworld ---
    private static final int MAP_WIDTH_TILES = 38;
    private static final int MAP_HEIGHT_TILES = 28;
    private final int safeTileX_Real = 15;
    private final int safeTileY_Real = 10;
    
    public Overworld_2()
    {
        super(MAP_WIDTH_TILES, MAP_HEIGHT_TILES);    

        loadLayers();
        scaleWorldMap();    
        loadCollisionMap();
        setupPlayer();
        
        spawnEnemies(); 
        spawnPotions(); 
        
        scrollToPlayer();
        
        // Muat Latar Depan _5
        Foreground foreground = new Foreground(MAP_WIDTH_TILES, MAP_HEIGHT_TILES, SCALE, "objects_2.png");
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
             System.err.println("Gagal membuat Player di Overworld_2: " + e.getMessage());
        }
    }
    
    /**
     * Implementasi spesifik untuk Level 5
     */
    @Override
    protected void spawnEnemies() {
        if (player == null) return;
        int maxRealX = mapWidthTiles * TILE_SIZE * SCALE;
        int maxRealY = mapHeightTiles * TILE_SIZE * SCALE;
        
        // Contoh: Spawn 3 Slime dan 2 Goblin
        
        for (int i = 0; i < 5; i++) {
            spawnActor(new Goblin(), maxRealX, maxRealY); 
        }
    }
    
    /**
     * Implementasi spesifik untuk Level 5
     */
    @Override
    protected void spawnPotions() {
        if (player == null) return;
        int maxRealX = mapWidthTiles * TILE_SIZE * SCALE;
        int maxRealY = mapHeightTiles * TILE_SIZE * SCALE;
        
        // Spawn 2 Potion
        for (int i = 0; i < 2; i++) {
            spawnActor(new Potion(), maxRealX, maxRealY); 
        }
    }
    
    @Override
    protected String getCollisionCsvFile() {
        return "files/collision_5.csv"; 
    }

    @Override
    protected void loadLayers() {
        try {
            int mapPixelWidth = mapWidthTiles * TILE_SIZE;    
            int mapPixelHeight = mapHeightTiles * TILE_SIZE; 
            
            worldMap = new GreenfootImage(mapPixelWidth, mapPixelHeight);
            worldMap.setColor(greenfoot.Color.BLACK);   
            worldMap.fill(); 

            // Memuat lapisan BAWAH _5
            String[] layerFiles = {"ground_2.png"};
            
            for (String file : layerFiles) {
                try {
                    GreenfootImage layer = new GreenfootImage(file);
                    worldMap.drawImage(layer, 0, 0);  
                } catch (Exception innerEx) {
                    System.out.println("Catatan: Aset opsional '" + file + "' tidak ditemukan. Dilewati.");
                }
            }
        } catch (Exception e) {
            System.err.println("Layer image missing in Overworld_2. Error: " + e.getMessage());
            worldMap = new GreenfootImage(mapWidthTiles * TILE_SIZE, mapHeightTiles * TILE_SIZE);
            worldMap.setColor(greenfoot.Color.RED);
            worldMap.fill();
        }
    }
}

