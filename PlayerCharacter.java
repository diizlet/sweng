public abstract class PlayerCharacter extends GameCharacter implements Skillable {
    private final int maxHealthPoint;
    private int magicPoint;
    private final int maxMagicPoint;

    public PlayerCharacter(String name, int maxHp, int maxMp, int strength) {
        super(name, maxHp, strength);
        this.maxHealthPoint = maxHp;
        this.magicPoint = maxMp;
        this.maxMagicPoint = maxMp;
    }

    public int getMaxHealthPoint() {
        return maxHealthPoint;
    }

    public int getMagicPoint() {
        return magicPoint;
    }

    public void setMagicPoint(int mp) {
        this.magicPoint = Math.max(0, Math.min(maxMagicPoint, mp));
    }

    public int getMaxMagicPoint() {
        return maxMagicPoint;
    }

    public boolean canUseSkill() {
        return magicPoint >= getSkillMpCost();
    }

    public void heal(int amount) {
        int updated = Math.min(maxHealthPoint, getHealthPoint() + amount);
        setHealthPoint(updated);
    }

    public void restoreMana(int amount) {
        setMagicPoint(magicPoint + amount);
    }

    public GameCharacterStatus toStatus(int potionCount) {
        return new GameCharacterStatus(
                getName(),
                getHealthPoint(),
                maxHealthPoint,
                magicPoint,
                maxMagicPoint,
                getStrength(),
                false,
                potionCount
        );
    }
}