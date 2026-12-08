import java.util.ArrayList;
import java.util.List;

public class RealGameBackendClient implements GameBackendClient {
    private List<PlayerCharacter> party;
    private int currentActorIndex;
    private Dragon dragon;
    private Inventory inventory;
    private int turnCount;

    @Override
    public GameState startGame(Difficulty difficulty) {
        Difficulty selected = (difficulty != null) ? difficulty : Difficulty.NORMAL;

        this.party = new ArrayList<>();
        this.party.add(new Warrior("전사"));
        this.party.add(new Archer("궁수"));
        this.party.add(new Mage("마법사"));
        this.party.add(new Healer("힐러"));

        this.currentActorIndex = 0;
        this.dragon = new Dragon(selected);
        this.inventory = new Inventory(selected);
        this.turnCount = 1;

        PlayerCharacter currentActor = getCurrentActor();
        String introMessage = "[" + selected + " 난이도] 전투 시작! 보스 " + dragon.getName()
                + "(HP: " + dragon.getHealthPoint() + ")이(가) 나타났습니다.\n"
                + "현재 차례: " + currentActor.getName()
                + " (보유 포션 - 힐링: " + inventory.getHealingPotionCount()
                + "개, 마나: " + inventory.getManaPotionCount() + "개)";

        return buildGameState(GameState.Result.IN_PROGRESS, introMessage);
    }

    @Override
    public GameState submitAction(GameAction action) {
        if (party == null || dragon == null || inventory == null) {
            return startGame(Difficulty.NORMAL);
        }

        if (isPartyWiped()) {
            return buildGameState(GameState.Result.DEFEAT, "파티가 전멸하여 패배했습니다.");
        }
        if (dragon.isDead()) {
            return buildGameState(GameState.Result.VICTORY, "보스 " + dragon.getName() + "을(를) 물리쳤습니다!");
        }

        PlayerCharacter actor = getCurrentActor();
        StringBuilder log = new StringBuilder();
        log.append("[Turn ").append(turnCount).append("] ");

        // 1. 플레이어 행동 처리
        if (action == GameAction.ATTACK) {
            int beforeHp = dragon.getHealthPoint();
            actor.attack(dragon);
            if (dragon.getHealthPoint() < 0) {
                dragon.setHealthPoint(0);
            }
            int dealt = beforeHp - dragon.getHealthPoint();
            log.append(actor.getName()).append("의 기본 공격! ")
               .append(dragon.getName()).append("에게 ").append(dealt).append("의 피해를 입혔습니다.");
        } else if (action == GameAction.SKILL) {
            if (!actor.canUseSkill()) {
                String reason = actor.isSkillOnCooldown()
                        ? actor.getName() + "의 스킬이 쿨타임 중입니다. (남은 턴: " + actor.getSkillCooldown() + ")"
                        : "MP가 부족하여 " + actor.getSkillName() + "을(를) 사용할 수 없습니다.";
                return buildGameState(GameState.Result.IN_PROGRESS, reason);
            }
            String skillResult = actor.useSkill(dragon);
            log.append(skillResult);
        } else if (action == GameAction.USE_POTION) {
            String potionResult = handlePotionAction(actor);
            if (potionResult == null) {
                return buildGameState(GameState.Result.IN_PROGRESS, "사용 가능한 포션이 없습니다.");
            }
            log.append(potionResult);
        } else {
            return buildGameState(GameState.Result.IN_PROGRESS, "유효하지 않은 행동입니다.");
        }

        // 2. 플레이어 행동 직후 보스 처치 여부 확인
        if (dragon.isDead()) {
            log.append("\n").append(dragon.getName()).append("이(가) 쓰러졌습니다! 전투 승리!");
            return buildGameState(GameState.Result.VICTORY, log.toString());
        }

        // 3. 보스 Dragon 반격 턴 처리
        PlayerCharacter bossTarget = dragon.selectTarget(party);
        String bossLog = dragon.takeTurn(bossTarget);
        log.append("\n").append(bossLog);

        // 4. 보스 공격 직후 파티 전멸 여부 확인
        if (isPartyWiped()) {
            log.append("\n모든 파티원이 쓰러졌습니다... 전투 패배.");
            return buildGameState(GameState.Result.DEFEAT, log.toString());
        }

        // 5. 턴 종료 처리: 생존 파티원 쿨타임 감소 및 다음 행동 캐릭터 전환
        for (PlayerCharacter member : party) {
            if (!member.isDead()) {
                member.reduceCooldown();
            }
        }
        advanceToNextAliveActor();
        turnCount++;

        PlayerCharacter nextActor = getCurrentActor();
        log.append("\n다음 차례: ").append(nextActor.getName())
           .append(" (힐링 포션: ").append(inventory.getHealingPotionCount())
           .append("개, 마나 포션: ").append(inventory.getManaPotionCount()).append("개)");

        return buildGameState(GameState.Result.IN_PROGRESS, log.toString());
    }

    private String handlePotionAction(PlayerCharacter actor) {
        // 체력이 70% 미만이고 힐링 포션이 있으면 힐링 포션 우선 사용
        if (actor.getHealthPoint() < actor.getMaxHealthPoint() * 0.7 && inventory.hasHealingPotion()) {
            return inventory.useHealingPotion(actor);
        }
        // 마나가 부족하고 마나 포션이 있으면 마나 포션 사용
        if (actor.getMagicPoint() < actor.getSkillMpCost() && inventory.hasManaPotion()) {
            return inventory.useManaPotion(actor);
        }
        // 그 외 보유한 포션 중 사용 가능한 것 사용
        if (inventory.hasHealingPotion() && actor.getHealthPoint() < actor.getMaxHealthPoint()) {
            return inventory.useHealingPotion(actor);
        }
        if (inventory.hasManaPotion() && actor.getMagicPoint() < actor.getMaxMagicPoint()) {
            return inventory.useManaPotion(actor);
        }
        if (inventory.hasHealingPotion()) {
            return inventory.useHealingPotion(actor);
        }
        if (inventory.hasManaPotion()) {
            return inventory.useManaPotion(actor);
        }
        return null;
    }

    private PlayerCharacter getCurrentActor() {
        if (party.get(currentActorIndex).isDead()) {
            advanceToNextAliveActor();
        }
        return party.get(currentActorIndex);
    }

    private void advanceToNextAliveActor() {
        int size = party.size();
        for (int i = 1; i <= size; i++) {
            int nextIdx = (currentActorIndex + i) % size;
            if (!party.get(nextIdx).isDead()) {
                currentActorIndex = nextIdx;
                return;
            }
        }
    }

    private boolean isPartyWiped() {
        for (PlayerCharacter member : party) {
            if (!member.isDead()) {
                return false;
            }
        }
        return true;
    }

    private GameState buildGameState(GameState.Result result, String message) {
        PlayerCharacter currentActor = getCurrentActor();
        GameCharacterStatus playerStatus = currentActor.toStatus(inventory.getTotalPotionCount());
        GameCharacterStatus enemyStatus = dragon.toStatus();
        return new GameState(playerStatus, enemyStatus, result, message);
    }
}