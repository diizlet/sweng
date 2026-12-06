public abstract class PlayerCharacter extends GameCharacter implements Skillable {
    private final int maxHealthPoint;
    private int magicPoint;
    private final int maxMagicPoint;
    private int skillCooldown;

    public PlayerCharacter(String name, int maxHp, int maxMp, int strength) {
        super(name, maxHp, strength);
        this.maxHealthPoint = maxHp;
        this.magicPoint = maxMp;
        this.maxMagicPoint = maxMp;
        this.skillCooldown = 0;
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

    public int getSkillCooldown() {
        return skillCooldown;
    }

    public boolean isSkillOnCooldown() {
        return skillCooldown > 0;
    }

    public boolean canUseSkill() {
        return !isSkillOnCooldown() && magicPoint >= getSkillMpCost();
    }

    public void triggerCooldown() {
        this.skillCooldown = getSkillMaxCooldown();
    }

    public void reduceCooldown() {
        if (skillCooldown > 0) {
            skillCooldown--;
        }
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
                isSkillOnCooldown(),
                potionCount
        );
    }
}