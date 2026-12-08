public class Potion implements Usable {
    private static final int HEAL_AMOUNT = 50;
    private static final int RESTORE_MP_AMOUNT = 30;

    @Override
    public String getItemName() {
        return "회복 포션";
    }

    @Override
    public String use(PlayerCharacter target) {
        int beforeHp = target.getHealthPoint();
        int beforeMp = target.getMagicPoint();

        target.heal(HEAL_AMOUNT);
        target.restoreMana(RESTORE_MP_AMOUNT);

        int actualHealed = target.getHealthPoint() - beforeHp;
        int actualRestored = target.getMagicPoint() - beforeMp;

        return target.getName() + "이(가) " + getItemName() + "을(를) 사용해 HP "
                + actualHealed + ", MP " + actualRestored + "를 회복했습니다. (현재 HP: "
                + target.getHealthPoint() + "/" + target.getMaxHealthPoint()
                + ", MP: " + target.getMagicPoint() + "/" + target.getMaxMagicPoint() + ")";
    }
}