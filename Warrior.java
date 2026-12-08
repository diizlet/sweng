public class Warrior extends PlayerCharacter {
    public Warrior(String name) {
        super(name, 150, 30, 20);
    }

    @Override
    public String getSkillName() {
        return "강타";
    }

    @Override
    public int getSkillMpCost() {
        return 15;
    }

    @Override
    public String useSkill(GameCharacter target) {
        if (!canUseSkill()) {
            return "MP가 부족하여 " + getSkillName() + "을(를) 사용할 수 없습니다.";
        }

        setMagicPoint(getMagicPoint() - getSkillMpCost());
        int damage = (int) Math.round(getStrength() * 1.8);
        target.setHealthPoint(Math.max(0, target.getHealthPoint() - damage));
        return getName() + "의 " + getSkillName() + "! " + target.getName() + "에게 " + damage + "의 강력한 피해를 입혔습니다.";
    }
}