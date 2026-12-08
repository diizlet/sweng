public class Inventory {
    private int potionCount;
    private final Potion potion;

    public Inventory(Difficulty difficulty) {
        this.potionCount = getInitialPotionCount(difficulty);
        this.potion = new Potion();
    }

    private int getInitialPotionCount(Difficulty difficulty) {
        if (difficulty == Difficulty.EASY) {
            return 5;
        } else if (difficulty == Difficulty.HARD) {
            return 1;
        }
        return 3; // NORMAL 기본값
    }

    public int getPotionCount() {
        return potionCount;
    }

    public boolean hasPotion() {
        return potionCount > 0;
    }

    public String usePotion(PlayerCharacter target) {
        if (!hasPotion()) {
            return "남은 포션이 없습니다.";
        }
        potionCount--;
        return potion.use(target);
    }
}