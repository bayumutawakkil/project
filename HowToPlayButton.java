import greenfoot.*;

/**
 * Tombol untuk membuka HowToPlayMenu dari menu lain.
 */
public class HowToPlayButton extends Button 
{
    private World returnToWorld;

    /**
     * @param returnTo World (menu) yang memanggil tombol ini.
     */
    public HowToPlayButton(World returnTo)
    {
        this.returnToWorld = returnTo;
        // Panggil metode setupImage (Asumsi: / 2)
        super.setupImage("howtoplaybutton.png"); // Ganti dengan aset Anda
    }
    
    @Override
    protected void performAction()
    {
        if (returnToWorld != null) {
            // Tidak perlu ganti musik jika dari menu ke menu
            Greenfoot.setWorld(new HowToPlayMenu(returnToWorld));
        }
    }
}
