public class Inventory {
    private int healingPotionCount;
    private int manaPotionCount;
    private final HealingPotion healingPotion;
    private final ManaPotion manaPotion;

    public Inventory(Difficulty difficulty) {
        int initialCount = getInitialPotionCount(difficulty);
        this.healingPotionCount = initialCount;
        this.manaPotionCount = initialCount;
        this.healingPotion = new HealingPotion();
        this.manaPotion = new ManaPotion();
    }

    private int getInitialPotionCount(Difficulty difficulty) {
        if (difficulty == Difficulty.EASY) {
            return 5;
        } else if (difficulty == Difficulty.HARD) {
            return 1;
        }
        return 3; // NORMAL 기본값
    }

    public int getHealingPotionCount() {
        return healingPotionCount;
    }

    public int getManaPotionCount() {
        return manaPotionCount;
    }

    public int getTotalPotionCount() {
        return healingPotionCount + manaPotionCount;
    }

    public boolean hasHealingPotion() {
        return healingPotionCount > 0;
    }

    public boolean hasManaPotion() {
        return manaPotionCount > 0;
    }

    public String useHealingPotion(PlayerCharacter target) {
        if (!hasHealingPotion()) {
            return "남은 힐링 포션이 없습니다.";
        }
        healingPotionCount--;
        return healingPotion.use(target);
    }

    public String useManaPotion(PlayerCharacter target) {
        if (!hasManaPotion()) {
            return "남은 마나 포션이 없습니다.";
        }
        manaPotionCount--;
        return manaPotion.use(target);
    }
}