public class Healer extends PlayerCharacter {
    public Healer(String name) {
        super(name, 100, 80, 10);
    }

    @Override
    public String getSkillName() {
        return "치유의 빛";
    }

    @Override
    public int getSkillMpCost() {
        return 20;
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

        int healAmount = 40;
        heal(healAmount);
        return getName() + "의 " + getSkillName() + "! 체력을 " + healAmount + " 회복했습니다.";
    }
}