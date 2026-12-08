public class RealGameBackendTest {
    public static void main(String[] args) {
        GameBackendClient client = new RealGameBackendClient();
        GameState state = client.startGame(Difficulty.NORMAL);
        System.out.println(state.getMessage());
        System.out.println("----------------------------------------");

        GameAction[] sampleActions = {
            GameAction.SKILL,
            GameAction.ATTACK,
            GameAction.SKILL,
            GameAction.USE_POTION,
            GameAction.ATTACK
        };

        for (GameAction action : sampleActions) {
            if (state.getResult() != GameState.Result.IN_PROGRESS) {
                break;
            }
            System.out.println(">> 선택 행동: " + action);
            state = client.submitAction(action);
            System.out.println(state.getMessage());
            System.out.println("현재 플레이어 HP: " + state.getPlayer().getHealthPoint()
                    + "/" + state.getPlayer().getMaxHealthPoint()
                    + " | 보스 HP: " + state.getEnemy().getHealthPoint()
                    + "/" + state.getEnemy().getMaxHealthPoint());
            System.out.println("----------------------------------------");
        }
    }
}