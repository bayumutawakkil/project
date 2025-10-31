import greenfoot.*;

/**
 * Tombol untuk memilih Peta Dungeon.
 * Mengarah ke LevelMenu (mode Dungeon).
 */
public class DungeonButton extends Button // Asumsi extends Button
{
    public DungeonButton()
    {
        // Asumsi nama aset Anda
        super.setupImage("dungeon.png"); 
    }
    
    @Override
    protected void performAction()
    {
        // Arahkan ke LevelMenu, kirim "DUNGEON"
        Greenfoot.setWorld(new LevelMenu("DUNGEON"));
    }
}
