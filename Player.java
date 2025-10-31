import greenfoot.*;
import java.io.File;
import java.util.Arrays;

/**
 * Player Class (v4.1 - FIXED ExpBar)
 * - PERBAIKAN: Memperbaiki argumen yang salah saat memanggil konstruktor ExpBar.
 * - Menambahkan ExpBar (Bilah EXP).
 * - Menambahkan logika 'Run' (Lari) dengan Shift.
 * - Menambahkan 'checkPotionCollision()' untuk mengambil item.
 */
public class Player extends Actor {

    // --- Status & Statistik ---
    protected int maxHealth;
    protected int health;
    protected int level;
    protected int exp;
    protected int expToNextLevel;
    protected int attackDamage;
    
    // --- Atribut Animasi ---
    protected GreenfootImage[][] idleAnim;
    protected GreenfootImage[][] walkAnim;
    protected GreenfootImage[][] runAnim; // <-- BARU
    protected GreenfootImage[][] attackAnim;
    protected GreenfootImage[][] hurtAnim;
    protected GreenfootImage[][] deathAnim;

    // --- Status & Kontrol ---
    protected int direction = 0;
    protected boolean moving = false;
    protected boolean running = false; // <-- BARU
    protected boolean attacking = false, hurt = false, dead = false;
    protected int animIndex = 0, animDelay = 0;
    
    protected final int walkSpeed = 3; // Kecepatan jalan
    protected final int runSpeed = 5;  // <-- BARU: Kecepatan lari
    
    // --- Timer ---
    protected int victoryTimer = 0; 
    
    // --- Posisi Dunia ---
    protected int realX = 0, realY = 0;
    protected final String[] dirs = { "down", "left", "right", "up" };
    protected int scaleFactor = 1;
    
    // --- UI Element ---
    private HealthBar healthBar;
    private ExpBar expBar; // <-- BARU

    public Player(int scale) {
        this.scaleFactor = scale;

        // --- MEMUAT DATA DARI GameData ---
        this.level = GameData.instance.playerLevel;
        this.maxHealth = GameData.instance.playerMaxHealth;
        this.health = GameData.instance.playerCurrentHealth; 
        this.exp = GameData.instance.playerExp;
        this.attackDamage = GameData.instance.playerAttack;
        this.expToNextLevel = calculateExpToNextLevel(this.level);
        
        // --- HP RESET V3.9 ---
        if (this.health >= this.maxHealth) {
             this.health = this.maxHealth;
        } 
        GameData.instance.playerCurrentHealth = this.health;
        // ---------------------------------

        idleAnim = new GreenfootImage[4][];
        walkAnim = new GreenfootImage[4][];
        runAnim = new GreenfootImage[4][]; // <-- BARU
        attackAnim = new GreenfootImage[4][];
        hurtAnim = new GreenfootImage[4][];
        deathAnim = new GreenfootImage[4][];
        
        // --- MEMUAT DESAIN (ANIMASI) ---
        initializeAnimations(this.level);
        // -------------------------------
    }
    
    @Override
    protected void addedToWorld(World world) {
        // --- HealthBar ---
        healthBar = new HealthBar(this, this.maxHealth, this.health, 50, 6, "player");
        world.addObject(healthBar, getX(), getY() - getImage().getHeight() / 2 - 5);
        
        // --- ExpBar (PERBAIKAN v4.1) ---
        // Argumen yang benar: (Actor owner, int max, int current, int width, int height)
        expBar = new ExpBar(this, this.expToNextLevel, this.exp, 50, 4);
        // ---------------------------------
        
        world.addObject(expBar, getX(), getY() - getImage().getHeight() / 2 + 1);
    }

    public void act() {
        if (dead) {
            animate();
            return;
        }

        // --- Logika Victory Pause ---
        if (victoryTimer > 0) {
            victoryTimer--;
            animate(); 
            if (victoryTimer == 0) {
                Greenfoot.setWorld(new LevelCompleteMenu());
            }
            return; 
        }
        // ---------------------------------
        
        checkPotionCollision(); // <-- BARU
        handleAttack();
        handleMovement();
        animate();
        updateUiBars(); // <-- NAMA DIPERBARUI

        World world = getWorld();
        if (world instanceof BaseMap) {
            BaseMap baseMap = (BaseMap) world;
            setLocation(baseMap.VIEW_WIDTH / 2, baseMap.VIEW_HEIGHT / 2);
        }
    }
    
    /**
     * BARU (v4.0): Mengambil Potion
     */
    private void checkPotionCollision() {
        // Cek apakah Player bersentuhan dengan Potion
        Potion potion = (Potion) getOneIntersectingObject(Potion.class);
        if (potion != null) {
            int heal = potion.getHealAmount();
            setHealth(this.health + heal); // Menambah HP
            
            // Update HP bar (dan EXP bar, untuk konsistensi)
            updateUiBars(); 
            
            // Hapus potion dari dunia
            getWorld().removeObject(potion);
            
            // Greenfoot.playSound("heal.wav"); // Opsional: Tambahkan suara
        }
    }
    
    /**
     * DIPERBARUI (v4.0): Menggantikan updateHealthBar()
     */
    private void updateUiBars() {
        if (healthBar != null) {
            healthBar.update(this.health);
        }
        if (expBar != null) {
            expBar.update(this.exp, this.expToNextLevel); // Update EXP bar
        }
    }

    // --- Logika Status ---
    
    public void setHealth(int newHealth) {
        this.health = newHealth;
        if (this.health > this.maxHealth) {
            this.health = this.maxHealth;
        }
        // Pastikan HP bar juga ter-update
        if (healthBar != null) {
            healthBar.update(this.health);
        }
    }
    
    public void takeDamage(int damage) {
        if (dead) return;
        health -= damage;
        hurt = true;
        animIndex = 0; 
        
        // Simpan HP ke GameData setiap saat (untuk kasus mati)
        GameData.instance.playerCurrentHealth = this.health;

        if (health <= 0) {
            health = 0;
            die();
        }
    }
    
    private void die() {
    dead = true;
    animIndex = 0;
    if (healthBar != null) getWorld().removeObject(healthBar);
    if (expBar != null) getWorld().removeObject(expBar);

    GameData.instance.loadCheckpoint();
    GameData.requestFullReset = false;

    // ❌ Jangan reset currentLevelActive di sini!
    // GameData.instance.currentLevelActive = 0;  ← hapus baris ini
}
    
    /**
     * v3.9 - Logika Kemenangan
     */
    public void gainExp(int amount) {
        if (dead) return;
        exp += amount;
        
        System.out.println("Player mendapat " + amount + " EXP.");
        while (exp >= expToNextLevel) {
            levelUp();
        }
        
        GameData.instance.playerExp = this.exp;
        
        // Update EXP Bar
        if (expBar != null) {
            expBar.update(this.exp, this.expToNextLevel);
        }
        
        World world = getWorld();
        if (world != null) {
            java.util.List<Enemy> remainingEnemies = world.getObjects(Enemy.class);
            boolean allEnemiesDefeated = true;
            
            for (Enemy enemy : remainingEnemies) {
                if (enemy.isAlive()) { 
                    allEnemiesDefeated = false;
                    break;
                }
            }
            
            if (allEnemiesDefeated) {
                // --- KEMENANGAN TERDETEKSI ---
                
                // 1. **PERBAIKAN V3.9: PAKSA HP PENUH SEBELUM MENYIMPAN**
                this.health = this.maxHealth; // Player pulih!
                
                // 2. Simpan stats (termasuk HP penuh)
                saveStatsToGameData();
                
                // 3. Simpan level yang baru saja selesai
                GameData.instance.lastLevelCompleted = GameData.instance.currentLevelActive;
                
                // 4. Buka level berikutnya
                int nextLevelId = GameData.instance.currentLevelActive + 1;
                if (GameData.instance.maxLevelUnlocked < nextLevelId) {
                    GameData.instance.maxLevelUnlocked = nextLevelId;
                }
                
                // 5. Bersihkan level aktif
                GameData.instance.currentLevelActive = 0;
                
                // 6. Beri tahu Menu untuk TIDAK reset
                GameData.requestFullReset = false;
                
                // 7. MULAI JEDA KEMENANGAN (60 frame = 1 detik)
                victoryTimer = 60; 
            }
        }
    }
    
    private void levelUp() {
        level++;
        exp -= expToNextLevel;
        
        maxHealth += 25;
        health = maxHealth;
        attackDamage += 5;
        expToNextLevel = calculateExpToNextLevel(level);
        
        System.out.println("🎉 Player naik ke Level " + level + "! HP Max baru: " + maxHealth);
        
        initializeAnimations(this.level);
        
        // Update kedua bar
        if (healthBar != null) {
            healthBar.setMaxHealth(maxHealth);
            healthBar.update(health);
        }
        if (expBar != null) {
            expBar.update(this.exp, this.expToNextLevel);
        }
        
        saveStatsToGameData();
    }
    
    private void saveStatsToGameData() {
        GameData.instance.playerLevel = this.level;
        GameData.instance.playerExp = this.exp;
        GameData.instance.playerMaxHealth = this.maxHealth;
        GameData.instance.playerCurrentHealth = this.health; 
        GameData.instance.playerAttack = this.attackDamage;
    }
    
    private int calculateExpToNextLevel(int currentLevel) {
        return 100 + (currentLevel * 50);
    }

    // --- Logika Game ---
    private void handleAttack() {
        if (attacking || dead || victoryTimer > 0) return;
        
        MouseInfo mouse = Greenfoot.getMouseInfo();
        if (mouse != null && Greenfoot.mousePressed(null) && mouse.getButton() == 1) {
            attacking = true;
            animIndex = 0;
            animDelay = 0;
            checkEnemyHit();
        }
    }
    
    private void checkEnemyHit() {
        java.util.List<Enemy> enemies = getObjectsInRange(50, Enemy.class);
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                enemy.takeDamage(attackDamage, this);
            }
        }
    }

    /**
     * DIPERBARUI (v4.0): Menambahkan logika 'Run' (Lari)
     */
    private void handleMovement() {
        if (attacking || dead || victoryTimer > 0) return;

        int dx = 0, dy = 0;
        moving = false;
        running = false; // <-- BARU
        
        // Cek apakah Shift (tombol lari) ditekan
        boolean isShiftDown = Greenfoot.isKeyDown("shift");
        int currentSpeed = isShiftDown ? runSpeed : walkSpeed;

        if (Greenfoot.isKeyDown("w")) { dy -= currentSpeed; direction = 3; moving = true; }
        if (Greenfoot.isKeyDown("s")) { dy += currentSpeed; direction = 0; moving = true; }
        if (Greenfoot.isKeyDown("a")) { dx -= currentSpeed; direction = 1; moving = true; }
        if (Greenfoot.isKeyDown("d")) { dx += currentSpeed; direction = 2; moving = true; }
        
        // Tentukan status 'running' (untuk animasi)
        if (moving && isShiftDown) {
            running = true;
        }

        if (moving) {
            World world = getWorld();
            if (world instanceof BaseMap) {
                BaseMap baseMap = (BaseMap) world;
                
                int newX = realX + dx;
                int newY = realY + dy;

                if (!baseMap.isCollisionAt(newX, realY)) realX = newX;
                if (!baseMap.isCollisionAt(realX, newY)) realY = newY;
            }
        }
    }

    // --- ANIMASI (v4.0 - Menambahkan 'Run') ---
    protected void animate() {
        
        int currentSpeedLimit = 10;
        GreenfootImage[] currentAnim = null;
        boolean loop = true;

        // Prioritas: Dead > Attack > Hurt > Run > Walk > Idle
        if (dead) {
            currentAnim = deathAnim[direction];
            loop = false;
        } else if (attacking) {
            currentAnim = attackAnim[direction];
            loop = false;
            currentSpeedLimit = 4; // Serangan cepat
        } else if (hurt) {
            currentAnim = hurtAnim[direction];
            loop = false;
            currentSpeedLimit = 4;
        } else if (running) { // <-- BARU
            currentAnim = runAnim[direction];
            currentSpeedLimit = 6; // Animasi lari cepat
        } else if (moving) {
            currentAnim = walkAnim[direction];
            currentSpeedLimit = 8;
        } else {
            currentAnim = idleAnim[direction];
        }

        // --- Fallback ---
        if (currentAnim == null || currentAnim.length == 0) {
            if (dead) {
                Greenfoot.setWorld(new MapMenu()); 
                return;
            }
            
            // Fallback jika 'run' tidak ada tapi 'running' true
            if (running && (runAnim[direction] == null || runAnim[direction].length == 0)) {
                currentAnim = walkAnim[direction]; // Gunakan 'walk'
                currentSpeedLimit = 8;
            } else {
                currentAnim = moving ? walkAnim[direction] : idleAnim[direction];
            }
            
            loop = true;
            
            if (currentAnim == null || currentAnim.length == 0) {
                return;
            }
            
            if (attacking) attacking = false;
            if (hurt) hurt = false;
        }
        // --- Akhir Fallback ---

        animDelay++;
        if (animDelay < currentSpeedLimit) return;
        animDelay = 0;

        if (animIndex >= currentAnim.length) {
             animIndex = 0;
        }

        setImage(currentAnim[animIndex]);
        animIndex++;
        
        // Logika akhir frame
        if (animIndex >= currentAnim.length) {
            if (loop) {
                animIndex = 0;
            } else {
                animIndex = 0; 
                
                if (dead) {
                    animIndex = currentAnim.length - 1; 
                    Greenfoot.setWorld(new MapMenu()); // Kembali ke MapMenu
                }
                if (attacking) attacking = false;
                if (hurt) hurt = false;
            }
        }
    }
    
    // --- Metode Utilitas ---
    
    protected void initializeAnimations(int lvl) {
        System.out.println("Memuat aset untuk Level " + lvl);
        loadAllAnimationsForLevel(lvl);
        
        if (idleAnim[0] != null && idleAnim[0].length > 0) {
            setImage(idleAnim[0][0]);
        }
    }

    private void loadAllAnimationsForLevel(int lvl) {
        // Kita batasi maks level 3 untuk aset (default jika level > 3)
        int assetLevel = (lvl > 3) ? 3 : lvl;
        
        String base = "player/level" + assetLevel + "/";
        for (int i = 0; i < dirs.length; i++) {
            idleAnim[i] = loadAnimations(base + "idle/" + dirs[i]);
            walkAnim[i] = loadAnimations(base + "walk/" + dirs[i]);
            runAnim[i] = loadAnimations(base + "run/" + dirs[i]); // <-- BARU
            attackAnim[i] = loadAnimations(base + "attack/" + dirs[i]);
            hurtAnim[i] = loadAnimations(base + "hurt/" + dirs[i]);
            deathAnim[i] = loadAnimations(base + "death/" + dirs[i]);
        }
    }

    private GreenfootImage[] loadAnimations(String folderPath) {
        try {
            File dir = new File("images/" + folderPath);
            if (!dir.exists()) {
                // Jangan tampilkan error jika folder 'run' tidak ada
                if (level == 1 && !folderPath.contains("run")) {
                    System.err.println("Folder aset hilang: " + folderPath);
                }
                return new GreenfootImage[0];
            }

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
    public void setRealPosition(int x, int y) { realX = x; realY = y; }
    public boolean isAlive() { return !dead; }
}

