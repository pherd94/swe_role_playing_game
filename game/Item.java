package game;

public class Item {
    private final int id;
    private final String name;
    private final int healAmount;
    private int count;

    public Item(int id, String name, int healAmount, int count) {
        if (id < 0 || name == null || name.trim().isEmpty() || healAmount < 1 || count < 0)
            throw new IllegalArgumentException("Invalid item");
        this.id = id;
        this.name = name;
        this.healAmount = healAmount;
        this.count = count;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getHealAmount() { return healAmount; }
    public int getCount() { return count; }
    public boolean isAvailable() { return count > 0; }
    public void use() { if (isAvailable()) count--; }
}
