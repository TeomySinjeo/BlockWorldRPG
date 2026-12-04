package rpg.structural.facade;

public class GameFacade {
    private final GameWorld world;
    private final PlayerService playerService;
    private final QuestService questService;

    public GameFacade() {
        this.world = new GameWorld();
        this.playerService = new PlayerService();
        this.questService = new QuestService();
    }

    public String startGame() {
        String worldResult = world.load();
        String playerResult = playerService.spawnPlayer();
        String questResult = questService.startQuests();

        return worldResult + "\n"
                + playerResult + "\n"
                + questResult;
    }
}