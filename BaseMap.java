import greenfoot.*;
import java.io.*;
import java.util.List;

/**
 * BaseMap adalah kelas abstrak yang berfungsi sebagai World dasar.
 * v1.9 (Collision FIXED):
 * - MEMPERBAIKI bug 'copy-paste' di 'isCollisionAt()' di mana
 * 'topY' secara keliru menggunakan 'realX'.
 * v2.0 (UI Button):
 * - Menambahkan HowToPlayButton secara otomatis ke semua map.
 * - Memperbarui setPaintOrder untuk menyertakan Button.
 * v2.1 (Paint Order FIX):
 * - Memperbaiki setPaintOrder agar Button.class di atas Foreground.class.
 */
public abstract class BaseMap extends World {

    // --- Konstanta Umum ---
    public static final int TILE_SIZE = 16;
    public static final int SCALE = 2;

    // Dimensi Viewport (Ukuran Jendela Greenfoot)
    public static final int VIEW_WIDTH = 640;
    public static final int VIEW_HEIGHT = 480;

    // --- Atribut Umum ---
    protected int camX = 0, camY = 0;
    protected GreenfootImage worldMap; // Ini adalah gambar LENGKAP peta
    protected boolean[][] collisionMap;
    protected Player player; 

    protected final int mapWidthTiles;
    protected final int mapHeightTiles;

    // --- Konstruktor ---
    public BaseMap(int mapWidth, int mapHeight) {
        super(VIEW_WIDTH, VIEW_HEIGHT, 1, false);
        
        this.mapWidthTiles = mapWidth;
        this.mapHeightTiles = mapHeight;
        
        // <-- PERUBAHAN DI SINI: 'Button.class' sekarang yang PERTAMA -->
        // Ini memastikan tombol UI digambar di atas segalanya, termasuk Foreground.
        setPaintOrder(Button.class, Foreground.class, Player.class, HealthBar.class, ExpBar.class, Enemy.class, Potion.class);
        
        GreenfootImage bg = getBackground();
        bg.setColor(greenfoot.Color.BLACK);
        bg.fill();
        
        // <-- TAMBAHAN BARU: Menambahkan tombol HowToPlay ke kanan atas -->
        // Kita menggunakan 'this' sebagai 'returnToWorld'
        // Posisi (600, 30) adalah tetap di layar (visual) karena
        // tombol ini tidak ditangani oleh 'updateActorPositions'.
        int buttonX = VIEW_WIDTH - 40; // 40 piksel dari kanan
        int buttonY = 30;              // 30 piksel dari atas
        addObject(new HowToPlayButton(this), buttonX, buttonY);
    }
    
    // --- Method Abstrak (Harus Diimplementasikan oleh Subclass) ---
    protected abstract void loadLayers();
    protected abstract String getCollisionCsvFile();
    protected abstract void spawnEnemies(); // <-- BARU
    protected abstract void spawnPotions(); // <-- BARU

    // --- Method Umum ---
    
    public void act() {
        super.act(); 
        
        if (player != null && player.isAlive()) { // Hanya update jika player hidup
            scrollToPlayer(); 
            checkMenuKeys(); // Cek tombol 'H' dan 'P'
        }
        
        updateView(); 
        updateActorPositions(); 
    }
    
    protected void updateActorPositions() {
        List<Actor> actorsToScroll = getObjects(null); 

        for (Actor actor : actorsToScroll) {
            int realX = 0;
            int realY = 0;
            boolean needsScrolling = false;
            
            if (actor instanceof Enemy) {
                realX = ((Enemy) actor).getRealX();
                realY = ((Enemy) actor).getRealY();
                needsScrolling = true;
            } else if (actor instanceof HealthBar) {
                realX = ((HealthBar) actor).getOwnerRealX();
                realY = ((HealthBar) actor).getOwnerRealY();
                needsScrolling = true;
            } else if (actor instanceof ExpBar) { 
                realX = ((ExpBar) actor).getOwnerRealX();
                realY = ((ExpBar) actor).getOwnerRealY();
                needsScrolling = true;
            } else if (actor instanceof Potion) { 
                realX = ((Potion) actor).getRealX();
                realY = ((Potion) actor).getRealY();
                needsScrolling = true;
            } else if (actor instanceof Foreground) {
                realX = ((Foreground) actor).getRealX();
                realY = ((Foreground) actor).getRealY();
                needsScrolling = true;
            } else {
                // Aktor lain (seperti Player, Button, dll.) akan masuk ke sini.
                // 'continue' berarti posisi mereka TIDAK di-update oleh logika scrolling.
                // Inilah mengapa tombol tetap di posisinya (fixed).
                continue;
            }
            
            if (needsScrolling) {
                int visualX = realX - camX;
                int visualY = realY - camY;
                actor.setLocation(visualX, visualY);
            }
        }
    }


    protected void loadCollisionMap() {
        String csvFile = getCollisionCsvFile();
        collisionMap = new boolean[mapHeightTiles][mapWidthTiles];
        
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(csvFile);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            
            if (is == null) {
                System.err.println("Collision map file (" + csvFile + ") not found in classpath.");
            } else {
                String line;
                int y = 0;
                while ((line = br.readLine()) != null && y < mapHeightTiles) { 
                    String[] cells = line.split(",");
                    for (int x = 0; x < Math.min(cells.length, mapWidthTiles); x++) { 
                        collisionMap[y][x] = !cells[x].trim().equals("0");
                    }
                    y++;
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading collision map file. Error: " + e.getMessage());
        }
    }

    protected void scaleWorldMap() {
        if (worldMap != null) {
            worldMap.scale(worldMap.getWidth() * SCALE, worldMap.getHeight() * SCALE);
        }
    }

    protected void scrollToPlayer() {
        if (player == null) return; 
        
        camX = player.getRealX() - VIEW_WIDTH / 2;
        camY = player.getRealY() - VIEW_HEIGHT / 2;
    }

    protected void updateView() {
        GreenfootImage view = getBackground();
        view.setColor(greenfoot.Color.BLACK); 
        view.fill();
        
        if (worldMap != null) {
            view.drawImage(worldMap, -camX, -camY);
        }
    }

    /**
     * PERBAIKAN v1.9:
     * Memperbaiki bug di mana 'topY' menggunakan 'realX'.
     */
    public boolean isCollisionAt(int realX, int realY) {
        if (collisionMap == null) return false; 
            
        int halfTileScaled = (TILE_SIZE * SCALE) / 2;
        int tileSizeScaled = TILE_SIZE * SCALE;

        // Hitbox
        int leftX = realX - halfTileScaled + 5; 
        int rightX = realX + halfTileScaled - 5;
        // --- PERBAIKAN ---
        int topY = realY - halfTileScaled + 5;     // <-- Diperbaiki (menggunakan realY)
        // -----------------
        int bottomY = realY + halfTileScaled - 5;

        int tileLeft = leftX / tileSizeScaled;
        int tileRight = rightX / tileSizeScaled;
        int tileTop = topY / tileSizeScaled;
        int tileBottom = bottomY / tileSizeScaled;
                 
        if (tileLeft < 0 || tileRight >= mapWidthTiles || tileTop < 0 || tileBottom >= mapHeightTiles) {
             return true; 
        }

        for (int ty = tileTop; ty <= tileBottom; ty++) {
            for (int tx = tileLeft; tx <= tileRight; tx++) {
                 if (ty >= 0 && ty < collisionMap.length && tx >= 0 && tx < collisionMap[ty].length) {
                       if (collisionMap[ty][tx]) {
                             return true;
                       }
                 }
            }
        }
        return false;
    }
    
    protected void checkMenuKeys() {
        String key = Greenfoot.getKey();
        if (key != null) {
            if (key.equals("h")) {
                Greenfoot.stop(); 
                Greenfoot.setWorld(new HowToPlayMenu(this)); 
            }
            else if (key.equals("p")) {
                Greenfoot.stop(); 
                Greenfoot.setWorld(new SettingsMenu(this)); 
            }
        }
    }

    public int getCamX() { return camX; }
    public int getCamY() { return camY; }
    
    
    // --- METODE HELPER BARU (DIPINDAHKAN DARI Dungeon_1) ---
    
    /** * Helper BARU (v1.8) untuk spawn Aktor apa saja (Enemy atau Potion)
     * di lokasi acak yang valid.
     */
    protected void spawnActor(Actor actor, int maxRealX, int maxRealY) {
         // Pastikan player ada sebelum mencoba mendapatkan posisinya
         if (player == null) {
             System.err.println("BaseMap: Mencoba spawn Aktor sebelum Player dibuat.");
             return;
         }
         
         try {
             int randomX, randomY;
             do {
                 randomX = Greenfoot.getRandomNumber(maxRealX);
                 randomY = Greenfoot.getRandomNumber(maxRealY);
             } while (isCollisionAt(randomX, randomY) || 
                      (Math.abs(randomX - player.getRealX()) < 400 && Math.abs(randomY - player.getRealY()) < 400));
            
             // Atur posisi 'real' pada Aktor (jika Potion atau Enemy)
             if (actor instanceof Potion) {
                 ((Potion) actor).setRealPosition(randomX, randomY);
             } else if (actor instanceof Enemy) {
                 ((Enemy) actor).setRealPosition(randomX, randomY);
             }
             // (Foreground ditangani secara terpisah)
            
             addObject(actor, 0, 0); // Tambah di (0,0) agar tidak flash
            
         } catch (Exception e) {
             System.err.println("Gagal spawn Aktor ("+ actor.getClass().getName() +"): " + e.getMessage());
         }
    }
}

