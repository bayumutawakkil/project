import greenfoot.*;

/**
 * Tombol untuk mengakses pengaturan dari menu utama.
 */
public class SettingsButton extends Button
{
    public SettingsButton()
    {
        // Cukup panggil setupImage() dari induk
        super.setupImage("settingsbutton.png");
    }
    
    @Override
    protected void performAction()
    {
        // Pindah ke dunia (World) Pengaturan
        Greenfoot.setWorld(new SettingsMenu(getWorld())); // Kirim dunia sebelumnya sebagai argumen
    }
}