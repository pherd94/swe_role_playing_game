package game;

import java.util.concurrent.ThreadLocalRandom;

public class GameCharacter {
    private String name;
    private int healthPoint;
    private int maxHealthPoint;
    private int strength;
    private boolean lastHitCritical;

    public GameCharacter() { this("Character", 100, 10); }

    public GameCharacter(String name, int healthPoint, int strength) {
        setName(name);
        setMaxHealthPoint(healthPoint);
        setHealthPoint(healthPoint);
        setStrength(strength);
    }

    public int attack(GameCharacter enemy) {
        lastHitCritical = false;
        if (isDead() || enemy.isDead()) return 0;
        int damage = generateAttackHitPoint();
        enemy.setHealthPoint(enemy.getHealthPoint() - damage);
        return damage;
    }

    private int generateAttackHitPoint() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        long min = Math.max(1, (long) Math.ceil(strength * 0.8));
        long max = Math.max(min, (long) Math.floor(strength * 1.2));
        long damage = random.nextLong(min, max + 1);
        lastHitCritical = random.nextDouble() < 0.1;
        return (int) Math.min(Integer.MAX_VALUE, lastHitCritical ? damage * 2 : damage);
    }

    public boolean isDead() { return healthPoint == 0; }
    public boolean isLastHitCritical() { return lastHitCritical; }
    public void setLastHitCritical(boolean value) { lastHitCritical = value; }
    public String getName() { return name; }
    public int getHealthPoint() { return healthPoint; }
    public int getMaxHealthPoint() { return maxHealthPoint; }
    public int getStrength() { return strength; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name is empty");
        this.name = name;
    }
    public void setHealthPoint(int healthPoint) {
        this.healthPoint = Math.max(0, Math.min(maxHealthPoint, healthPoint));
    }
    public void setMaxHealthPoint(int maxHealthPoint) {
        if (maxHealthPoint < 1) throw new IllegalArgumentException("Invalid max HP");
        this.maxHealthPoint = maxHealthPoint;
        setHealthPoint(healthPoint);
    }
    public void setStrength(int strength) {
        if (strength < 1) throw new IllegalArgumentException("Invalid strength");
        this.strength = strength;
    }
}
