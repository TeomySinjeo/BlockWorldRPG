package rpg.structural.proxy;

public class RealSaveService implements SaveService {

    @Override
    public String saveGame(String saveName) {
        return "Мир сохранен: " + saveName;
    }
}