public class Archer extends PlayerCharacter {
    public Archer(String name) {
        super(name, 110, 50, 20);
    }

    @Override
    public String getSkillName() {
        return "연속 사격";
    }

    @Override
    public int getSkillMpCost() {
        return 15;
    }

    @Override
    public int getSkillMaxCooldown() {
        return 2;
    }

    @Override
    public String useSkill(GameCharacter target) {
        if (isSkillOnCooldown()) {
            return getName() + "의 스킬이 쿨타임 중입니다. (남은 턴: " + getSkillCooldown() + ")";
        }
        if (getMagicPoint() < getSkillMpCost()) {
            return "MP가 부족하여 " + getSkillName() + "을(를) 사용할 수 없습니다.";
        }

        setMagicPoint(getMagicPoint() - getSkillMpCost());
        triggerCooldown();

        int singleHit = (int) Math.round(getStrength() * 0.9);
        int totalDamage = singleHit * 2;
        target.setHealthPoint(Math.max(0, target.getHealthPoint() - totalDamage));
        return getName() + "의 " + getSkillName() + "! 화살 2발이 명중해 " + target.getName() + "에게 총 " + totalDamage + "의 피해를 입혔습니다.";
    }
}