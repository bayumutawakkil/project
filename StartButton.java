import greenfoot.*;

/**
 * Tombol Start (v1.1)
 * PERUBAHAN: Sekarang mengarah ke LevelMenu (Map Menu v1.0).
 */
public class StartButton extends Button // Asumsi extends Button
{
    public StartButton()
    {
        // Cukup panggil setupImage() dari induk
        super.setupImage("startbutton.png");
    }
    
    @Override
    protected void performAction()
    {
        // Arahkan ke Map Menu (yang sekarang bernama LevelMenu)
        Greenfoot.setWorld(new MapMenu()); 
    }
}
