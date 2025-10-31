import greenfoot.*;

/**
 * Potion (v1.0)
 * Actor sederhana yang bisa diambil Player untuk memulihkan HP.
 * Memiliki realX/Y agar bisa di-scroll oleh BaseMap.
 */
public class Potion extends Actor
{
    protected int realX = 0;
    protected int realY = 0;
    
    // Jumlah HP yang dipulihkan
    private int healAmount = 25; 

    public Potion()
    {
        setImage("potion.png"); // Pastikan Anda punya aset 'potion.png'
    }
    
    public int getHealAmount() {
        return healAmount;
    }
    
    // --- Metode yang dibutuhkan oleh BaseMap (Scrolling) ---
    
    public int getRealX() { return realX; }
    public int getRealY() { return realY; }
    public void setRealPosition(int x, int y) {
        realX = x;
        realY = y;
    }
}
