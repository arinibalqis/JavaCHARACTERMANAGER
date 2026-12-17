
package com.unpri.charactermanager.model;

public class Character {

    private int id;
    private String name;
    private int level;
    private CharacterType type;
    private int hitPoints;
    private int attack;
    private int mana;

    // Constructor pertama
    public Character(String name, int level, CharacterType type) {
        this(0, name, level, type);
    }

    // Constructor kedua
    public Character(int id, String name, int level, CharacterType type) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.type = type;
        this.mana = 100;

        calculateStats();
    }

    // Menghitung HP dan attack berdasarkan tipe karakter
    private void calculateStats() {

        switch (type) {

            case WARRIOR:
                hitPoints = 150 + (level * 20);
                attack = 20 + (level * 5);
                break;

            case MAGE:
                hitPoints = 90 + (level * 10);
                attack = 35 + (level * 7);
                break;

            case ARCHER:
                hitPoints = 110 + (level * 15);
                attack = 25 + (level * 6);
                break;

            case ASSASSIN:
                hitPoints = 100 + (level * 12);
                attack = 30 + (level * 8);
                break;
        }
    }

    // Getter dan setter ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter dan setter name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter dan setter level
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
        calculateStats();
    }

    // Getter dan setter type
    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        this.type = type;
        calculateStats();
    }

    // Getter dan setter hitPoints
    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    // Getter dan setter attack
    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    // Getter mana
    public int getMana() {
        return mana;
    }

    // Setter mana dengan validasi
    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException(
                "Mana tidak boleh bernilai negatif!"
            );
        }

        this.mana = mana;
    }

    // Mengecek apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Method level up
    public void levelUp() {
        level++;
        calculateStats();
    }

    // Menampilkan informasi karakter
    @Override
    public String toString() {
        return "Character{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", level=" + level +
                ", type=" + type +
                ", hitPoints=" + hitPoints +
                ", attack=" + attack +
                ", mana=" + mana +
                '}';
    }
}
