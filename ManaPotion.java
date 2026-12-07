public class ManaPotion implements Usable {
    private static final int RESTORE_AMOUNT = 30;

    @Override
    public String getItemName() {
        return "마나 포션";
    }

    @Override
    public String use(PlayerCharacter target) {
        int beforeMp = target.getMagicPoint();
        target.restoreMana(RESTORE_AMOUNT);
        int actualRestored = target.getMagicPoint() - beforeMp;
        return target.getName() + "이(가) " + getItemName() + "을(를) 사용해 MP를 "
                + actualRestored + " 회복했습니다. (현재 MP: "
                + target.getMagicPoint() + "/" + target.getMaxMagicPoint() + ")";
    }
}