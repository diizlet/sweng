public class HealingPotion implements Usable {
    private static final int HEAL_AMOUNT = 50;

    @Override
    public String getItemName() {
        return "힐링 포션";
    }

    @Override
    public String use(PlayerCharacter target) {
        int beforeHp = target.getHealthPoint();
        target.heal(HEAL_AMOUNT);
        int actualHealed = target.getHealthPoint() - beforeHp;
        return target.getName() + "이(가) " + getItemName() + "을(를) 사용해 HP를 "
                + actualHealed + " 회복했습니다. (현재 HP: "
                + target.getHealthPoint() + "/" + target.getMaxHealthPoint() + ")";
    }
}