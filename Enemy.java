import greenfoot.*;
import java.io.File;
import java.util.Arrays;

/**
 * Kelas dasar ABSTRAK untuk semua musuh.
 * v1.4: Memperbarui metode 'initialize' dan 'loadAll' untuk
 * mendukung subfolder level (misal: /enemy/slime/level1/)
 * (Struktur ini meniru 'Player.java')
 */
public abstract class Enemy extends Actor
{
    // --- Atribut Animasi ---
    protected GreenfootImage[][] idleAnim;
    protected GreenfootImage[][] walkAnim;
    protected GreenfootImage[][] attackAnim;
    protected GreenfootImage[][] hurtAnim;
    protected GreenfootImage[][] deathAnim;

    // --- Status & Kontrol ---
    protected int direction = 0; 
    protected boolean moving = false, attacking = false, hurt = false, dead = false;
    protected int animIndex = 0, animDelay = 0;
    protected final int delaySpeed = 8;
    protected int speed = 2; // Kecepatan gerak enemy
    
    // --- Posisi Dunia ---
    protected int realX = 0, realY = 0;
    protected final String[] dirs = { "down", "left", "right", "up" };
    protected int scaleFactor = 1;

    // --- Atribut Status ---
    protected int health;
    protected int maxHealth;
    protected int expReward;
    protected int attackDamage;
    protected HealthBar healthBar;
    
    // Timer
    protected int deathTimer = 60; // Waktu sebelum hilang setelah mati

    public Enemy(int maxHealth, int health, int expReward, int attackDamage, int scale) {
        this.maxHealth = maxHealth;
        this.health = health;
        this.expReward = expReward;
        this.attackDamage = attackDamage;
        this.scaleFactor = scale;
        
        // Inisialisasi array animasi
        idleAnim = new GreenfootImage[4][];
        walkAnim = new GreenfootImage[4][];
        attackAnim = new GreenfootImage[4][];
        hurtAnim = new GreenfootImage[4][];
        deathAnim = new GreenfootImage[4][];
    }

    /**
     * Dipanggil saat Actor ditambahkan ke World.
     */
    @Override
    protected void addedToWorld(World world) {
        // (Asumsi HealthBar.java v1.1 ada)
        healthBar = new HealthBar(this, this.maxHealth, this.health, 40, 5, "enemy");
        world.addObject(healthBar, getX(), getY() - 30);
    }
    
    /**
     * Metode act() dasar untuk Enemy.
     */
    public void act() 
    {
        if (getWorld() == null) return; 

        if (dead) {
            animate();
            deathTimer--;
            if (deathTimer <= 0) {
                getWorld().removeObject(this); 
            }
            return;
        }
        
        // (Logika AI akan dipanggil oleh subclass, seperti Slime.act())
        
        // Animasikan
        animate();
    }
    
    // --- Logika Status ---

    public void takeDamage(int damage, Actor attacker) {
        if (dead) return;
        
        health -= damage;
        hurt = true; 
        animIndex = 0;
        animDelay = 0;
        
        if (healthBar != null) {
            healthBar.update(health);
        }
        
        if (health <= 0) {
            health = 0;
            die(attacker);
        }
    }

    private void die(Actor attacker) {
        dead = true;
        animIndex = 0;
        animDelay = 0;
        
        if (attacker instanceof Player) {
            ((Player) attacker).gainExp(this.expReward);
        }
        
        if (healthBar != null) {
            getWorld().removeObject(healthBar);
        }
    }

    public boolean isAlive() {
        return !dead;
    }
    
    // --- Logika Animasi (Mirip seperti Player) ---

    protected void animate() {
        animDelay++;
        if (animDelay < delaySpeed) return;
        animDelay = 0;

        GreenfootImage[] currentAnim = null;
        boolean loop = true;

        if (dead) {
            currentAnim = deathAnim[direction];
            loop = false;
        } else if (hurt) {
            currentAnim = hurtAnim[direction];
            loop = false;
        } else if (attacking) {
            currentAnim = attackAnim[direction];
            loop = false;
        } else if (moving) {
            currentAnim = walkAnim[direction];
        } else {
            currentAnim = idleAnim[direction];
        }

        // Fallback (Jika aset tidak ada)
        if (currentAnim == null || currentAnim.length == 0) {
            if (dead) {
                getWorld().removeObject(this);
                return;
            }
            currentAnim = idleAnim[direction]; 
            loop = true;
            if (currentAnim == null || currentAnim.length == 0) return; 
            
            if (hurt) hurt = false;
            if (attacking) attacking = false;
        }
        
        if (animIndex >= currentAnim.length) {
            animIndex = 0;
        }

        setImage(currentAnim[animIndex]);
        animIndex++;
        
        if (animIndex >= currentAnim.length) {
            if (loop) {
                animIndex = 0;
            } else {
                animIndex = 0; 
                if (dead) animIndex = currentAnim.length - 1; 
                if (attacking) attacking = false;
                if (hurt) hurt = false;
            }
        }
    }

    // --- Metode Utilitas Aset (Baru v1.4, meniru Player.java) ---
    
    /**
     * @param enemyType Tipe musuh (misal: "slime", "goblin")
     * @param level Level visual aset (misal: 1, 2, atau 3)
     */
    protected void initializeAnimations(String enemyType, int level) {
        System.out.println("Memuat aset untuk " + enemyType + " Level " + level);
        loadAllAnimationsForEnemy(enemyType, level);
        
        if (idleAnim[0] != null && idleAnim[0].length > 0) {
             setImage(idleAnim[0][0]);
        }
    }

    /**
     * Membangun path (jalur) dan memuat semua aset animasi.
     */
    private void loadAllAnimationsForEnemy(String enemyType, int level) {
        // Path baru: "enemy/slime/level1/"
        String base = "enemy/" + enemyType + "/level" + level + "/";
        
        for (int i = 0; i < dirs.length; i++) {
            idleAnim[i] = loadAnimations(base + "idle/" + dirs[i]);
            walkAnim[i] = loadAnimations(base + "walk/" + dirs[i]);
            attackAnim[i] = loadAnimations(base + "attack/" + dirs[i]);
            hurtAnim[i] = loadAnimations(base + "hurt/" + dirs[i]);
            deathAnim[i] = loadAnimations(base + "death/" + dirs[i]);
        }
    }

    /**
     * Metode helper (pembantu) untuk memuat satu set frame animasi.
     * (Sama persis dengan metode di Player.java)
     */
    private GreenfootImage[] loadAnimations(String folderPath) {
        try {
            File dir = new File("images/" + folderPath);
            if (!dir.exists()) return new GreenfootImage[0];

            File[] files = dir.listFiles((d, name) -> name.toLowerCase().endsWith(".png"));
            if (files == null || files.length == 0) return new GreenfootImage[0];
            
            Arrays.sort(files); 

            GreenfootImage[] frames = new GreenfootImage[files.length];
            for (int i = 0; i < files.length; i++) {
                String filePath = folderPath + "/" + files[i].getName();
                GreenfootImage img = new GreenfootImage(filePath);
                img.scale(img.getWidth() * scaleFactor, img.getHeight() * scaleFactor);
                frames[i] = img;
            }
            return frames;
        } catch (Exception e) {
            System.err.println("Error memuat animasi dari: " + folderPath);
            return new GreenfootImage[0];
        }
    }
    
    // --- Getter dan Setter ---
    
    public int getRealX() { return realX; }
    public int getRealY() { return realY; }
    public void setRealPosition(int x, int y) {
        realX = x;
        realY = y;
    }
}

