public class Mage extends PlayerCharacter {
    public Mage(String name) {
        super(name, 90, 100, 10);
    }

    @Override
    public String getSkillName() {
        return "파이어볼";
    }

    @Override
    public int getSkillMpCost() {
        return 25;
    }

    @Override
    public int getSkillMaxCooldown() {
        return 3;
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

        int damage = 35;
        target.setHealthPoint(Math.max(0, target.getHealthPoint() - damage));
        return getName() + "의 " + getSkillName() + "! 화염 폭발로 " + target.getName() + "에게 " + damage + "의 마법 피해를 입혔습니다.";
    }
}