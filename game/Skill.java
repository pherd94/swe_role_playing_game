package game;

public class Skill {
    private final int id;
    private final String name;
    private final int damage;
    private final int cooldown;
    private int remainingCooldown;

    public Skill(int id, String name, int damage, int cooldown) {
        if (id < 0 || name == null || name.trim().isEmpty() || damage < 1 || cooldown < 0)
            throw new IllegalArgumentException("Invalid skill");
        this.id = id;
        this.name = name;
        this.damage = damage;
        this.cooldown = cooldown;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getDamage() { return damage; }
    public int getCooldown() { return cooldown; }
    public int getRemainingCooldown() { return remainingCooldown; }
    public boolean isReady() { return remainingCooldown == 0; }
    public void use() { if (isReady()) remainingCooldown = cooldown; }
    public void tick() { if (remainingCooldown > 0) remainingCooldown--; }
}
