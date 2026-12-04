package rpg.structural.proxy;

import java.util.Objects;

public class SaveServiceProxy implements SaveService {
    private final SaveService realSaveService;
    private final boolean accessGranted;

    public SaveServiceProxy(SaveService realSaveService,
                            boolean accessGranted) {
        this.realSaveService = Objects.requireNonNull(realSaveService);
        this.accessGranted = accessGranted;
    }

    @Override
    public String saveGame(String saveName) {
        if (!accessGranted) {
            return "У вас нет прав";
        }

        return realSaveService.saveGame(saveName);
    }
}