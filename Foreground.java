import greenfoot.*;

/**
 * Aktor ini adalah lapisan 'Latar Depan' (Foreground).
 * v1.2: Menambahkan realX/Y dan getter/setter
 * agar posisinya bisa tetap (fixed) dan di-scroll oleh BaseMap.
 */
public class Foreground extends Actor
{
    // --- Posisi Dunia (BARU) ---
    protected int realX = 0;
    protected int realY = 0;
    
    /**
     * @param mapWidthTiles Lebar peta (dalam ubin)
     * @param mapHeightTiles Tinggi peta (dalam ubin)
     * @param scale Faktor skala (misal: 2)
     * @param topLayerAsset Nama file untuk lapisan atas (misal: "objects_top_1.png")
     */
    public Foreground(int mapWidthTiles, int mapHeightTiles, int scale, String topLayerAsset)
    {
        // 1. Tentukan ukuran peta (sama seperti worldMap)
        int mapPixelWidth = mapWidthTiles * BaseMap.TILE_SIZE;
        int mapPixelHeight = mapHeightTiles * BaseMap.TILE_SIZE;
        
        GreenfootImage foregroundMap = new GreenfootImage(mapPixelWidth, mapPixelHeight);
        
        // 2. Muat aset "Latar Depan"
        try {
            GreenfootImage topLayer = new GreenfootImage(topLayerAsset); // <-- MENGGUNAKAN VARIABEL
            foregroundMap.drawImage(topLayer, 0, 0);
        } catch (Exception e) {
            System.err.println("Aset Latar Depan ('" + topLayerAsset + "') hilang.");
            foregroundMap.setColor(new greenfoot.Color(255, 0, 255, 100)); // Pink transparan
            foregroundMap.fill();
        }
        
        // 3. Skala gambar (sama seperti worldMap)
        foregroundMap.scale(foregroundMap.getWidth() * scale, foregroundMap.getHeight() * scale);
        
        // 4. Atur gambar Actor ini
        setImage(foregroundMap);
    }
    
    // --- Getter dan Setter (BARU) ---
    
    public int getRealX() { return realX; }
    public int getRealY() { return realY; }
    public void setRealPosition(int x, int y) {
        realX = x;
        realY = y;
    }
}

